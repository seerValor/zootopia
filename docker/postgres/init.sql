create table if not exists animals (
    id serial primary key,
    name varchar(100) not null,
    species varchar(100) not null,
    age integer,
    legs integer,
    food varchar(20),
    coat varchar(100),
    area varchar(20)
    created_at timestamp default current_timestamp,
    updated_at timestamp default null
);

insert into animals (name, species) values
('asd', 'lev'),
('dsa', 'volk')
on conflict do nothing;