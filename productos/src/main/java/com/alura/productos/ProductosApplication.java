package com.alura.productos;

import com.alura.productos.model.Producto;
import com.alura.productos.repository.ProductoRepositorio;
import com.alura.productos.service.ProductoServicio;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ProductosApplication implements CommandLineRunner {
	@Autowired
	ProductoServicio servicio;

	public static void main(String[] args) {
		SpringApplication.run(ProductosApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ProductoRepositorio repositorio;
		Scanner teclado = new Scanner(System.in);
		int opc;
		//Menu
		do {
			System.out.println("""
				1. Crear producto
				2. Listar todos los productos
				3. Buscar producto por ID
				4. Actualizar producto
				5. Eliminar producto
				0. Salir
				""");
			opc = Integer.parseInt(teclado.nextLine());

			switch (opc){
				case 1 -> {
					System.out.println("=== CREACION DE PRODUCTO ===");
					System.out.println("Ingrese el nombre del producto: ");
					var nombre = teclado.nextLine();
					System.out.println("Ingrese el valor del producto: ");
					var precio = Double.parseDouble(teclado.nextLine());
					teclado.nextLine();
					System.out.println("Ingrese la cantidad disponible: ");
					var cantidad = Integer.parseInt(teclado.nextLine());

					Producto producto = new Producto(nombre, precio, cantidad);
					servicio.crearProducto(producto);

				}
				case 2 -> {
					List<Producto> lista = servicio.listarTodos();
					for (Producto p : lista){
						System.out.println(p);
					}
				}
				case 3 -> {
					System.out.println("Ingrese el ID: ");
					long idBuscado = Long.parseLong(teclado.nextLine());
					try {
						Producto encontrado = servicio.buscarPorId(idBuscado);
						System.out.println("Producto encontrado: ");
						System.out.println(encontrado);
					}catch (EntityNotFoundException e){
						System.out.println("X " + e.getMessage());
					}
				}
				case 4 -> {
					System.out.println("=== ACTUALIZAR PRODUCTO ===");
					System.out.println("Ingrese el ID del producto a modificar: ");
					long idBuscado = Long.parseLong(teclado.nextLine());
					System.out.println("Ingrese el nuevo nombre: ");
					var nuevoNombre = teclado.nextLine();
					System.out.println("Ingrese el nuevo valor del producto: ");
					var nuevoPrecio = Double.parseDouble(teclado.nextLine());
					System.out.println("Ingrese la nueva cantidad disponible: ");
					var nuevaCantidad = Integer.parseInt(teclado.nextLine());

					servicio.actualizarProducto(idBuscado, nuevoNombre, nuevoPrecio, nuevaCantidad);
				}
				case 5 -> {
					System.out.println("=== ELIMINAR PRODUCTO ===");
					System.out.println("Ingrese el ID del producto a eliminar: ");
					var idBuscado = Long.parseLong(teclado.nextLine());
					servicio.eliminarProducto(idBuscado);
					System.out.println("Producto Eliminado");
				}
				case 0 -> {
					System.out.println("Saliendo de la aplicacion...");
				}
			}

		}while(opc != 0);


	}
}

