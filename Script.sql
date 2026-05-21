create database db_ninjas;

use db_ninjas;

create table ninjas (
    id int primary key auto_increment not null,
    nome varchar(100) not null,
    jutsu varchar(30) not null,
    nivel varchar(30) not null,
    idade int not null,
    vila varchar(80) not null
);

insert into ninjas (nome, jutsu, nivel, idade, vila) values
('Naruto Uzumaki', 'Ninjutsu', 'Genin', 16, 'Vila da Folha'),
('Sasuke Uchiha', 'Ninjutsu', 'Jounin', 17, 'Vila da Folha'),
('Rock Lee', 'Taijutsu', 'Chuunin', 17, 'Vila da Folha'),
('Itachi Uchiha', 'Genjutsu', 'Jounin', 21, 'Vila da Folha');

select * from ninjas;
