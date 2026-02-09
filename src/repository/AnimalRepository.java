package repository;

import model.Animal;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;
import java.util.List;

public class AnimalRepository {

    //Сохранить животное
    public void save(Animal animal) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(animal);
            transaction.commit();
            System.out.println("Животное сохранено через Hibernate: " + animal);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    // Получить всех животных
    public List<Animal> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Animal> query = session.createQuery("FROM Animal", Animal.class);
            return query.list();
        } catch (Exception e) {
            System.out.println("Ошибка получения животных: " + e.getMessage());
            return List.of();
        }
    }

    // Найти по ID
    public Animal findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Animal.class, id);
        } catch (Exception e) {
            System.out.println("Ошибка поиска животного: " + e.getMessage());
            return null;
        }
    }

    // Удалить по ID
    public boolean delete(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Animal animal = session.get(Animal.class, id);
            if (animal != null) {
                session.remove(animal);
                transaction.commit();
                System.out.println("Животное удалено: " + animal);
                return true;
            }
            return false;

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Ошибка удаления: " + e.getMessage());
            return false;
        }
    }

    // Обновить животное
    public void update(Animal animal) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(animal); // или session.update(animal)
            transaction.commit();
            System.out.println("Животное обновлено: " + animal);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Ошибка обновления: " + e.getMessage());
        }
    }

    // Найти по виду (HQL - Hibernate Query Language)
    public List<Animal> findBySpecies(String species) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Animal> query = session.createQuery(
                    "FROM Animal WHERE species = :species", Animal.class);
            query.setParameter("species", species);
            return query.list();
        } catch (Exception e) {
            System.out.println("Ошибка поиска по виду: " + e.getMessage());
            return List.of();
        }
    }

    // Поиск по имени (частичное совпадение)
    public List<Animal> findByNameLike(String namePattern) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Animal> query = session.createQuery(
                    "FROM Animal WHERE name LIKE :pattern", Animal.class);
            query.setParameter("pattern", "%" + namePattern + "%");
            return query.list();
        } catch (Exception e) {
            System.out.println("Ошибка поиска по имени: " + e.getMessage());
            return List.of();
        }
    }
}
