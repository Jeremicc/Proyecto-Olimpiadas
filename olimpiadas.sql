create database olimpiadas;
use olimpiadas;

create table sede (
idsede char(8) primary key,
presupuesto double not null,
complejo varchar(80) not null
);

create table complejo_deportivo (
idcomplejo char(8) primary key,
localizacion varchar(80) not null,
jefe varchar(20) not null,
area_ocupada varchar(80) not null,
idsede char(8),
foreign key (idsede) references sede (idsede)
);

create table area (
idarea char(8) primary key,
descripcion varchar(40) not null,
localizacion varchar(40) not null,
idcomplejo char(8),
foreign key (idcomplejo) references complejo_deportivo (idcomplejo)
);

create table evento (
idevento char(8) primary key,
fecha varchar(12) not null,
duracion varchar(20) not null,
participantes int not null,
comisarios int not null,
idcomplejo char(8),
foreign key (idcomplejo) references complejo_deportivo (idcomplejo)
);

create table comisario (
idcomisario char(8) primary key,
nombre varchar(45) not null
);

create table detalle (
idevento char(8),
idcomisario char(8),
rol varchar(45) not null,
primary key (idevento, idcomisario),
foreign key (idevento) references evento (idevento),
foreign key (idcomisario) references comisario (idcomisario)
);

insert into sede (idsede, presupuesto, complejo) values
('S001', 500.00, 'Estadio Mansiche'),
('S002', 450.00, 'Polideportivo de Trujillo'),
('S003', 680.00, 'Complejo Deportivo Huanchaco'),
('S004', 320.00, 'Centro de Alto Rendimiento'),
('S005', 451.00, 'Complejo Deportivo La Libertad');

insert into complejo_deportivo (idcomplejo, localizacion, jefe, area_ocupada, idsede) values
('D001', 'Av. César Vallejo', 'Juan Pérez', '6000 m2', 'S005'),
('D002', 'Av. principal de Huanchaco', 'María López', '10,000 m2', 'S003'),
('D003', 'Av. José de la Torre Ugarte', 'Carlos Sánchez', '30,000 m2', 'S001'),
('D004', 'Av. América Norte', 'Ana Torres', '5000 m2', 'S002'),
('D005', 'Av. Juan Pablo II', 'Jorge Castillo', '7000 m2', 'S004');

insert into area (idarea, descripcion, localizacion, idcomplejo) values
('A001', 'Área de fútbol', 'Area A', 'D003'),
('A002', 'Cancha de basquet', 'Area B', 'D004'),
('A003', 'Espacios recreativos', 'Area C', 'D001'),
('A004', 'deportes acuáticos', 'Area D', 'D002'),
('A005', 'Atletismo', 'Area E', 'D005');

insert into evento (idevento, fecha, duracion, participantes, comisarios, idcomplejo) values
('E001', '2024-07-20', '3 horas', 20, 4, 'D003'),
('E002', '2024-08-10', '4 horas', 30, 8, 'D002'),
('E003', '2024-10-18', '7 horas', 45, 7, 'D001'),
('E004', '2024-04-25', '3 horas', 10, 6, 'D005'),
('E005', '2024-12-01', '9 horas', 25, 5, 'D004');

insert into comisario (idcomisario, nombre) values
('C001', 'Roberto Díaz'),
('C002', 'Lucía González'),
('C003', 'Fernando Jiménez'),
('C004', 'Patricia Ruiz'),
('C005', 'Javier Martínez');

insert into detalle (idevento, idcomisario, rol) values
('E001', 'C002', 'Supervisión de Competencias'),
('E002', 'C003', 'Mantenimiento del Orden'),
('E003', 'C004', 'Control de Accesos'),
('E004', 'C005', 'Resolución de Conflictos'),
('E005', 'C001', 'Evaluación de Incidencias');