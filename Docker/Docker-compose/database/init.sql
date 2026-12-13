use student_db;

create table if not exists students(
    id int primary key auto_increment,
    name varchar(20) not null,
    course varchar(20) 
);

