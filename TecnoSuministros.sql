CREATE DATABASE TecnoSuministros;

USE TecnoSuministros;

CREATE TABLE usuario(
	id_usuario int primary key auto_increment,
    Nombre_usuario varchar(45),
    contraseña varchar(45),
    estado boolean
);

INSERT INTO usuario VALUES
(1,'admin','123',1);

CREATE TABLE  Categorias(
	id_categorias int primary key auto_increment,
    Nombre_categoria varchar(45),
    estado boolean
);

INSERT INTO Categorias (Nombre_categoria, estado) VALUES
('Laptops', true),
('Componentes de PC', true),
('Periféricos', true),
('Redes y conectividad', true),
('Almacenamiento', true),
('Monitores', true),
('Impresoras', false),
('Accesorios móviles', false),
('Software', true),
('Energía y UPS', true);


-- Tabla de Clientes
CREATE TABLE Clientes(
	idCliente INT PRIMARY KEY AUTO_INCREMENT,
    NombreCliente VARCHAR(50) NOT NULL,
    ApellidoCliente VARCHAR(50) NOT NULL,
    Cedula BIGINT NOT NULL,
    Telefono BIGINT,
    Mail VARCHAR(100),
    estado BOOLEAN
);

-- Clientes con datos realistas
INSERT INTO Clientes (NombreCliente, ApellidoCliente, Cedula, Telefono, Mail, estado) VALUES
('Santiago', 'Morales', 1012345678, 3104567890, 'santiago.morales@gmail.com', true),
('María', 'Fernández', 1023456789, 3115678901, 'maria.fernandez@hotmail.com', true),
('Andrés', 'García', 1034567890, 3126789012, 'andres.garcia@yahoo.com', false),
('Catalina', 'Rodríguez', 1045678901, 3137890123, 'catalina.rodriguez@gmail.com', true),
('Felipe', 'Sánchez', 1056789012, 3148901234, 'felipe.sanchez@outlook.com', true),
('Daniela', 'Ruiz', 1067890123, 3159012345, 'daniela.ruiz@gmail.com', true),
('Mateo', 'Castro', 1078901234, 3160123456, 'mateo.castro@gmail.com', true),
('Valeria', 'Mendoza', 1089012345, 3171234567, 'valeria.mendoza@hotmail.com', false),
('Sebastián', 'Ortega', 1090123456, 3182345678, 'sebastian.ortega@gmail.com', true),
('Isabela', 'Patiño', 1101234567, 3193456789, 'isabela.patino@gmail.com', true);


-- Tabla de Proveedores
CREATE TABLE Proveedores(
	idProveedor INT PRIMARY KEY,
	Nombre_Proveedor VARCHAR(45),
    Referencia_Proveedor VARCHAR(40), -- NIT/Cédula como números
    Telefono_Proveedor VARCHAR(20),
    Email_Proveedor VARCHAR(45),
    Contacto_Proveedor VARCHAR(45),
	Dirreccion_Proveedor VARCHAR(45),
    estado BOOLEAN
);

-- Proveedores con referencias numéricas (tipo NIT o cédula)
INSERT INTO Proveedores (idProveedor, Nombre_Proveedor, Referencia_Proveedor, Telefono_Proveedor, Email_Proveedor, Contacto_Proveedor, Dirreccion_Proveedor, estado) VALUES
(1, 'Intel Corp', '900123456', '3001234567', 'contacto@intel.com', 'Jorge Restrepo', 'Cra 10 #20-30', true),
(2, 'Kingston', '800234567', '3012345678', 'ventas@kingston.com', 'Laura Vélez', 'Av. Siempre Viva 742', true),
(3, 'Asus Latam', '830345678', '3023456789', 'soporte@asus.com', 'Ricardo Gómez', 'Calle 45 #23-12', true),
(4, 'HP Colombia', '890456789', '3034567890', 'hp@hp.com', 'Diana Torres', 'Transv 3 #12-44', false),
(5, 'Western Digital', '860567890', '3045678901', 'info@wd.com', 'Carlos Herrera', 'Calle 11 #33-10', true),
(6, 'TP-Link', '845678901', '3056789012', 'ventas@tplink.com', 'Sofía Ruiz', 'Av. 68 #70-20', true),
(7, 'Logitech', '812345678', '3067890123', 'ventas@logitech.com', 'Miguel Patiño', 'Cl. 22 #18-50', true),
(8, 'Dell', '899876543', '3078901234', 'soporte@dell.com', 'Andrea Gallego', 'Cra 15 #40-25', true),
(9, 'Seagate', '878901234', '3089012345', 'servicio@seagate.com', 'Andrés Silva', 'Cll 50 #28-10', false),
(10, 'Eaton UPS', '867890123', '3090123456', 'eaton@eaton.com', 'Julián Acosta', 'Calle 12 #56-89', true);


CREATE TABLE Producto(
	id_producto int primary key auto_increment,
    Nombre_producto varchar(45),
    id_categorias int,
    precio bigint,
    cantidad int,
    cantidad_minima int,
    descripcion varchar(100),
    estado boolean,
    foreign key (id_categorias) references Categorias(id_categorias)
);

INSERT INTO Producto (Nombre_producto, id_categorias, precio, cantidad, cantidad_minima, descripcion, estado) VALUES
('Laptop Dell Inspiron 15', 1, 2800000, 10, 2, 'Portátil 15" Intel i5, 8GB RAM, 512GB SSD', true),
('Memoria RAM Kingston 8GB', 2, 160000, 50, 10, 'DDR4 2666MHz', true),
('Mouse Logitech M170', 3, 45000, 100, 20, 'Inalámbrico USB', true),
('Switch TP-Link 8 puertos', 4, 130000, 15, 5, 'Gigabit Ethernet', true),
('Disco Duro WD 1TB', 5, 250000, 20, 5, 'SATA 3.5"', true),
('Monitor ASUS 24"', 6, 650000, 12, 3, 'Full HD 1920x1080', true),
('UPS Eaton 800VA', 10, 320000, 7, 2, 'Protección de energía', true),
('Teclado mecánico Logitech', 3, 210000, 8, 2, 'RGB, switches rojos', true),
('Router TP-Link Archer C6', 4, 220000, 9, 2, 'AC1200 Wi-Fi dual band', true),
('SSD Kingston 480GB', 5, 290000, 18, 4, '2.5" SATA III', true);



CREATE TABLE cabecera_venta(
	idCabeceraVenta int primary key auto_increment,
    idCliente int,
    valorPagar double,
    fecha_venta date,
    estado boolean,
    foreign key (idCliente) references Clientes(idCliente)
);

CREATE TABLE detalle_venta(
	idDetalleVenta int primary key auto_increment,
    idCabeceraVenta int,
    idProducto int,
    cantidad int,
    precioUnitario double,
    subtotal double,
    descuento double,
    iva double,
    totalPagar double,
    estado boolean,
    foreign key (idCabeceraVenta) references cabecera_venta(idCabeceraVenta),
    foreign key (idProducto) references Producto(id_producto)
);

CREATE TABLE cabecera_Compra(
	idCabeceraCompra int primary key auto_increment,
    idProveedor int,
    valorPagar double,
    fecha_compra date,
    estado boolean,
    foreign key (idProveedor) references Proveedores(idProveedor)
);
