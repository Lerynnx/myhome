-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 12-06-2022 a las 22:14:31
-- Versión del servidor: 10.4.24-MariaDB
-- Versión de PHP: 8.1.6

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `tienda_my_home`
--
CREATE DATABASE IF NOT EXISTS `tienda_my_home` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `tienda_my_home`;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categorias`
--

CREATE TABLE `categorias` (
  `id` int(11) NOT NULL,
  `nombre` varchar(255) DEFAULT NULL,
  `descripcion` varchar(255) NOT NULL DEFAULT 'sin descripción'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `categorias`
--

INSERT INTO `categorias` (`id`, `nombre`, `descripcion`) VALUES
(1, 'Cuadros', 'Pinturas de distintos tipos.'),
(2, 'Jarrones', 'Jarrones y macetas variadas'),
(3, 'Lámparas', 'Lámparas de mesa y de suelo.');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `configuracion`
--

CREATE TABLE `configuracion` (
  `id` int(11) NOT NULL,
  `clave` varchar(255) DEFAULT NULL,
  `valor` varchar(255) DEFAULT NULL,
  `tipo` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `configuracion`
--

INSERT INTO `configuracion` (`id`, `clave`, `valor`, `tipo`) VALUES
(1, 'factura', '11', 'numérico');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalles_pedido`
--

CREATE TABLE `detalles_pedido` (
  `id` int(11) NOT NULL,
  `id_pedido` int(11) NOT NULL,
  `id_producto` int(11) NOT NULL,
  `precio_unidad` float NOT NULL,
  `unidades` int(11) NOT NULL,
  `impuesto` float NOT NULL DEFAULT 0,
  `total` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `detalles_pedido`
--

INSERT INTO `detalles_pedido` (`id`, `id_pedido`, `id_producto`, `precio_unidad`, `unidades`, `impuesto`, `total`) VALUES
(29, 25, 2, 10.45, 2, 0, 20.9),
(30, 25, 5, 23.99, 1, 0, 23.99),
(31, 26, 17, 20.89, 1, 0, 20.89),
(32, 26, 20, 20.89, 2, 0, 41.78),
(33, 26, 6, 34.89, 1, 0, 34.89),
(34, 27, 17, 20.89, 1, 0, 20.89),
(35, 27, 2, 10.45, 1, 0, 10.45),
(36, 27, 6, 34.89, 3, 0, 104.67),
(37, 31, 2, 10.45, 1, 0, 10.45),
(38, 32, 5, 23.99, 2, 0, 47.98),
(39, 33, 2, 10.45, 1, 0, 10.45),
(40, 34, 5, 23.99, 2, 0, 47.98),
(41, 35, 6, 34.89, 2, 0, 69.78),
(42, 36, 3, 50.99, 1, 0, 50.99),
(43, 37, 3, 50.99, 1, 0, 50.99),
(44, 37, 5, 23.99, 3, 0, 71.97);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `metodos_pago`
--

CREATE TABLE `metodos_pago` (
  `id` int(11) NOT NULL,
  `metodo_pago` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `metodos_pago`
--

INSERT INTO `metodos_pago` (`id`, `metodo_pago`) VALUES
(1, 'Tarjeta'),
(2, 'PayPal');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `opciones_menu`
--

CREATE TABLE `opciones_menu` (
  `id` int(11) NOT NULL,
  `id_rol` int(11) DEFAULT NULL,
  `nombre_opcion` varchar(255) DEFAULT NULL,
  `url_opcion` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `opciones_menu`
--

INSERT INTO `opciones_menu` (`id`, `id_rol`, `nombre_opcion`, `url_opcion`) VALUES
(1, 1, 'Catálogo', '/'),
(2, 3, 'Catálogo', '/'),
(3, 3, 'Carrito', '/carrito'),
(4, 1, 'Carrito', '/carrito'),
(5, 1, 'Perfil', '/perfil'),
(6, 2, 'Perfil', '/perfil'),
(7, 4, 'Perfil', '/perfil'),
(8, 1, 'Historial Pedidos', '/pedidos'),
(9, 2, 'Gestionar Productos', '/administracion/gestProductos'),
(10, 4, 'Gestionar Productos', '/administracion/gestProductos'),
(11, 2, 'Gestionar Clientes', '/administracion/gestClientes'),
(12, 4, 'Gestionar Clientes', '/administracion/gestClientes'),
(13, 2, 'Procesar Envío Pedidos', '/administracion/processPedidos'),
(14, 4, 'Procesar Cancelaciones Pedidos', '/administracion/processCancelaciones'),
(15, 4, 'Procesar Envío Pedidos', '/administracion/processPedidos'),
(16, 4, 'Gestionar Empleados', '/administracion/gestEmpleados'),
(18, 4, 'Importar Productos', '/administracion/importarProductos'),
(19, 2, 'Exportar Productos', '/administracion/exportarProductos'),
(20, 4, 'Exportar Productos', '/administracion/exportarProductos');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pedidos`
--

CREATE TABLE `pedidos` (
  `id` int(11) NOT NULL,
  `id_usuario` int(11) DEFAULT NULL,
  `fecha` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `metodo_pago` varchar(255) DEFAULT NULL,
  `estado` varchar(255) DEFAULT NULL,
  `num_factura` varchar(255) DEFAULT NULL,
  `total` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `pedidos`
--

INSERT INTO `pedidos` (`id`, `id_usuario`, `fecha`, `metodo_pago`, `estado`, `num_factura`, `total`) VALUES
(25, 1, '2022-06-02 20:23:32', 'PayPal', 'cancelado', '1', 44.89),
(26, 1, '2022-06-12 10:46:27', 'Tarjeta', 'pendiente envio', '2', 97.56),
(27, 1, '2022-06-02 16:37:59', 'PayPal', 'pendiente envio', '3', 136.01),
(31, 1, '2022-06-12 10:47:08', 'PayPal', 'pendiente cancelación', '4', 10.45),
(32, 1, '2022-06-02 16:31:37', 'Tarjeta', 'enviado', '5', 47.98),
(33, 3, '2022-06-12 10:43:35', 'PayPal', 'cancelado', '6', 10.45),
(34, 3, '2022-06-02 19:38:25', 'Tarjeta', 'pendiente envio', '7', 47.98),
(35, 3, '2022-06-02 20:11:19', 'Tarjeta', 'pendiente cancelación', '8', 69.78),
(36, 3, '2022-06-07 20:13:44', 'PayPal', 'pendiente cancelación', '9', 50.99),
(37, 3, '2022-06-12 10:11:56', 'PayPal', 'pendiente envio', '10', 122.96);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `id` int(11) NOT NULL,
  `id_categoria` int(11) NOT NULL DEFAULT 0,
  `nombre` varchar(255) NOT NULL DEFAULT 'sin nombre',
  `descripcion` varchar(255) NOT NULL DEFAULT 'sin descripción',
  `precio` double NOT NULL DEFAULT 0,
  `stock` int(11) NOT NULL DEFAULT 0,
  `fecha_alta` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `impuesto` float NOT NULL DEFAULT 0,
  `imagen` varchar(255) NOT NULL DEFAULT 'no image',
  `baja` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`id`, `id_categoria`, `nombre`, `descripcion`, `precio`, `stock`, `fecha_alta`, `impuesto`, `imagen`, `baja`) VALUES
(1, 1, 'Cuadro abstracto morado', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 0, '2022-06-02 20:38:23', 0, '/images/imagesProducts/producto1.jpg', 0),
(2, 3, 'Lámpara pequeña de mesa', 'Lámpara muy luminosa que permite bombillas que no emiten calor y su forma es muy moderna.', 10.45, 15, '2022-05-31 18:37:48', 0, '/images/imagesProducts/producto2.jpg', 0),
(3, 3, 'Lámpara grande de pie blanca', 'Lámpara muy luminosa que permite bombillas que no emiten calor y su forma es muy moderna.', 50.99, 12, '2022-06-12 10:31:55', 0, '/images/imagesProducts/producto3.jpg', 0),
(4, 2, 'Jarrón pequeño de cristal', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 18.07, 4, '2022-05-31 18:37:53', 0, '/images/imagesProducts/producto4.jpg', 0),
(5, 1, 'Cuadro abstracto azul y rojo', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 23.99, 17, '2022-06-12 10:31:55', 0, '/images/imagesProducts/producto5.jpg', 0),
(6, 2, 'Jarrón mediano verde claro', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 34.89, 6, '2022-05-31 18:37:55', 0, '/images/imagesProducts/producto6.jpg', 0),
(7, 2, 'Jarrón mediano cristal', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 36.89, 3, '2022-05-31 18:38:00', 0, '/images/imagesProducts/producto7.jpg', 0),
(8, 2, 'Jarrón pequeño amarillo', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 39.89, 3, '2022-05-31 18:38:04', 0, '/images/imagesProducts/producto8.jpg', 0),
(9, 2, 'Jarrón mediano verde claro', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 35.89, 3, '2022-05-31 18:38:03', 0, '/images/imagesProducts/producto9.jpg', 0),
(10, 2, 'Jarrón pequeño azúl oscuro de cristal', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 34.89, 4, '2022-06-07 20:07:36', 0, '/images/imagesProducts/producto10.jpg', 0),
(11, 2, 'Jarrón pequeño gris', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 33.89, 3, '2022-05-31 18:38:10', 0, '/images/imagesProducts/producto11.jpg', 0),
(12, 2, 'Jarrón mediano blanco', 'Jarrón ideal para colocar en mesas y decorar habitaciones. Es bastante pesado para evitar que se vuelque y es muy resistente.', 24.89, 3, '2022-05-31 18:38:14', 0, '/images/imagesProducts/producto12.jpg', 0),
(13, 1, 'Cuadro de tela pequeño', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 1, '2022-05-31 18:38:17', 0, '/images/imagesProducts/producto13.jpg', 0),
(14, 1, 'Cuadro de tela grande', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 1, '2022-05-31 18:38:15', 0, '/images/imagesProducts/producto14.jpg', 0),
(15, 1, 'Cuadro abstracto multicolor', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 1, '2022-05-31 18:38:20', 0, '/images/imagesProducts/producto15.jpg', 0),
(16, 1, 'Cuadro abstracto rojo y blanco', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 1, '2022-05-31 18:38:23', 0, '/images/imagesProducts/producto16.jpg', 0),
(17, 1, 'Cuadro abstracto azúl y morado', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 5, '2022-05-31 18:38:28', 0, '/images/imagesProducts/producto17.jpg', 0),
(18, 1, 'Cuadro abstracto azúl y amarillo', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 1, '2022-06-12 10:41:40', 0, '/images/imagesProducts/producto18.jpg', 1),
(19, 1, 'Cuadro abstracto azúl y naranja', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 1, '2022-05-31 18:38:31', 0, '/images/imagesProducts/producto19.jpg', 0),
(20, 1, 'Cuadro abstracto azúl y marrón', 'Cuadro que transmite muchas sensaciones y es muy ligero. Podemos ponerlo en cualquier lugar porque aporta mucha vitalidad.', 20.89, 12, '2022-05-31 18:38:33', 0, '/images/imagesProducts/producto20.jpg', 0),
(21, 3, 'Lámpara grande de pie negra', 'Lámpara muy luminosa que permite bombillas que no emiten calor y su forma es muy moderna.', 10.45, 2, '2022-05-31 18:38:39', 0, '/images/imagesProducts/producto21.jpg', 0),
(22, 3, 'Lámpara pequeña faro', 'Lámpara muy luminosa que permite bombillas que no emiten calor y su forma es muy moderna.', 10.45, 2, '2022-05-31 18:38:42', 0, '/images/imagesProducts/producto22.jpg', 0),
(23, 3, 'Lámpara oriental', 'Lámpara muy luminosa que permite bombillas que no emiten calor y su forma es muy moderna.', 10.45, 29, '2022-05-31 18:38:40', 0, '/images/imagesProducts/producto23.jpg', 0),
(24, 3, 'Lámpara pequeña candelabro', 'Lámpara muy luminosa que permite bombillas que no emiten calor y su forma es muy moderna.', 10.45, 2, '2022-05-31 18:38:43', 0, '/images/imagesProducts/producto24.jpg', 0),
(25, 3, 'Lámpara grande pie vintage', 'Lámpara muy luminosa que permite bombillas que no emiten calor y su forma es muy moderna.', 10.45, 2, '2022-05-31 18:38:46', 0, '/images/imagesProducts/producto25.jpg', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `roles`
--

CREATE TABLE `roles` (
  `id` int(11) NOT NULL,
  `rol` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `roles`
--

INSERT INTO `roles` (`id`, `rol`) VALUES
(1, 'Cliente'),
(2, 'Empleado'),
(3, 'Anonimo'),
(4, 'Administrador');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `id_rol` int(11) NOT NULL DEFAULT 3,
  `email` varchar(255) NOT NULL DEFAULT 'sin datos',
  `clave` varchar(255) NOT NULL DEFAULT 'sin datos',
  `nombre` varchar(255) NOT NULL DEFAULT 'sin datos',
  `apellido1` varchar(255) NOT NULL DEFAULT 'sin datos',
  `apellido2` varchar(255) NOT NULL DEFAULT 'sin datos',
  `direccion` varchar(255) NOT NULL DEFAULT 'sin datos',
  `provincia` varchar(255) NOT NULL DEFAULT 'sin datos',
  `localidad` varchar(255) NOT NULL DEFAULT 'sin datos',
  `telefono` varchar(255) NOT NULL DEFAULT 'sin datos',
  `dni` varchar(255) NOT NULL DEFAULT 'sin datos',
  `baja` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `id_rol`, `email`, `clave`, `nombre`, `apellido1`, `apellido2`, `direccion`, `provincia`, `localidad`, `telefono`, `dni`, `baja`) VALUES
(1, 1, 'cliente1@gmail.com', 'HXINBYF2nLLDoJdrpSasw5FahLIi/kw2B9mlTSHu2HunZQiN0sSTDldQO+FjgDxm', 'ClienteUno', 'CliApeUno', 'CliApeDos', 'Calle Manzanos', 'Valladolid', 'Medina del campo', '123456789', '123456789A', 0),
(2, 2, 'empleado1@gmail.com', 'XMFwauix8KtHH/EcN8ZJdAw8Z3NyLBbcgU4tRF2brAe70f37/+WfwyDhYokUZeev', 'Empleado', 'ApeEmpUno', 'ApeEmpDos', 'sin datos', 'sin datos', 'sin datos', '0', '122345678P', 1),
(3, 1, 'cliente2@gmail.com', 'ktB2si5WefXL0LOPsMVZa7iVLRSvMPhoP04vqlxPjYIoEDraSx/P+6KgxMQHXqO7', 'Jose', 'Ramiro', 'Gómez', 'Calle Trigo', 'Valladolid', 'Medina del Campo', '988877678', '123345678L', 0),
(4, 2, 'empleado2@gmail.com', '5lAhE5QrhNMx69+VkX/iaoZ5gFNWH58mAnws4UNtEWgOQeS6VZ/3kd4eS8VUNpq6', 'EmpleadoDos', 'EmpleApeUno', 'EmpleApeDos', 'Calle Mayor', 'Madrid', 'Madrid', '987765432', '233456787H', 0),
(5, 4, 'admin1@gmail.com', 'ia8fz6pu92ny+R1F2CSkpggjl/DdCmQnxcbGnKxSgMFlZTA+p9kOCc4LfUPRoM3F', 'Administrador', 'AdmApeUno', 'AdmApeDos', 'Calle Tomillo', 'Valencia', 'sin datos', '0', '441235678V', 0),
(15, 1, 'cliente3@gmail.com', 'WOaYVcvCQy/u8MlwecOYm7husiwYpOrV8XFeehX1snRGem4Befe4P0N+evt3ITpr', 'ClienteTres', 'CliApeTres', 'CliApeTres', 'Calle Mayor', 'Salamanca', 'sin datos', '567765890', '233456700H', 1),
(22, 4, 'admin@admin.com', 'HXINBYF2nLLDoJdrpSasw5FahLIi/kw2B9mlTSHu2HunZQiN0sSTDldQO+FjgDxm', 'admin', 'sin datos', 'sin datos', 'sin datos', 'sin datos', 'sin datos', '0', 'sin datos', 0);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `categorias`
--
ALTER TABLE `categorias`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `configuracion`
--
ALTER TABLE `configuracion`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `detalles_pedido`
--
ALTER TABLE `detalles_pedido`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_pedido` (`id_pedido`),
  ADD KEY `id_producto` (`id_producto`);

--
-- Indices de la tabla `metodos_pago`
--
ALTER TABLE `metodos_pago`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `opciones_menu`
--
ALTER TABLE `opciones_menu`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_rol` (`id_rol`);

--
-- Indices de la tabla `pedidos`
--
ALTER TABLE `pedidos`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_usuario` (`id_usuario`);

--
-- Indices de la tabla `productos`
--
ALTER TABLE `productos`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_categoria` (`id_categoria`);

--
-- Indices de la tabla `roles`
--
ALTER TABLE `roles`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`),
  ADD KEY `id_rol` (`id_rol`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `categorias`
--
ALTER TABLE `categorias`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `configuracion`
--
ALTER TABLE `configuracion`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `detalles_pedido`
--
ALTER TABLE `detalles_pedido`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=47;

--
-- AUTO_INCREMENT de la tabla `metodos_pago`
--
ALTER TABLE `metodos_pago`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `opciones_menu`
--
ALTER TABLE `opciones_menu`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT de la tabla `pedidos`
--
ALTER TABLE `pedidos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=39;

--
-- AUTO_INCREMENT de la tabla `productos`
--
ALTER TABLE `productos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=167;

--
-- AUTO_INCREMENT de la tabla `roles`
--
ALTER TABLE `roles`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `detalles_pedido`
--
ALTER TABLE `detalles_pedido`
  ADD CONSTRAINT `detalles_pedido_ibfk_1` FOREIGN KEY (`id_pedido`) REFERENCES `pedidos` (`id`),
  ADD CONSTRAINT `detalles_pedido_ibfk_2` FOREIGN KEY (`id_producto`) REFERENCES `productos` (`id`);

--
-- Filtros para la tabla `opciones_menu`
--
ALTER TABLE `opciones_menu`
  ADD CONSTRAINT `opciones_menu_ibfk_1` FOREIGN KEY (`id_rol`) REFERENCES `roles` (`id`);

--
-- Filtros para la tabla `pedidos`
--
ALTER TABLE `pedidos`
  ADD CONSTRAINT `pedidos_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id`);

--
-- Filtros para la tabla `productos`
--
ALTER TABLE `productos`
  ADD CONSTRAINT `productos_ibfk_1` FOREIGN KEY (`id_categoria`) REFERENCES `categorias` (`id`);

--
-- Filtros para la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD CONSTRAINT `usuarios_ibfk_1` FOREIGN KEY (`id_rol`) REFERENCES `roles` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
