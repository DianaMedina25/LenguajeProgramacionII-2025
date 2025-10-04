package com.jpa.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.jpa.dao.ClassCrudEmpleadoImp;
import com.jpa.modelo.TblEmpleado;

public class TestEmpleado {

	public static void main(String[] args) {
		// Realizamos la respectiva instancia 
		ClassCrudEmpleadoImp crud= new ClassCrudEmpleadoImp();
		TblEmpleado emp =new TblEmpleado();
		
		/*
		//insertamos datos
		emp.setNombre("Julio");
		emp.setApellido("Mendoza");
		emp.setDni("74644516");
		emp.setEmail("202413576@cibertec.edu.pe");
		emp.setSexo("f");
		emp.setTelf("959961900");
		Date fecha = new Date();
		Date fechasql=new Date(fecha.getTime());
		emp.setFechanac(fechasql);
		//invocamos el metodo de regstrar
		crud.registrarEmpleado(emp);
		//enviamos mensaje por pantalla
		System.out.println("Datos registrados en la base de datos");

		*/
		//*****************************************************
		/*
		//insertamos datos
				emp.setNombre(" Myrella");
				emp.setApellido(" Portillo");
				emp.setDni("74644515");
				emp.setEmail("202413578@cibertec.edu.pe");
				emp.setSexo("m");
				emp.setTelf("852147993");
				emp.setFechanac(fechasql);
				//invocamos el metodo de regstrar
				crud.registrarEmpleado(emp);
		
				//*****************************************************
				
				//insertamos datos
						emp.setNombre(" Jose");
						emp.setApellido(" Chavarria");
						emp.setDni("746445174");
						emp.setEmail("202413576@cibertec.edu.pe");
						emp.setSexo("m");
						emp.setTelf("959961900");
						emp.setFechanac(fechasql);
						//invocamos el metodo de regstrar
						crud.registrarEmpleado(emp);
						//*****************************************************
						
						//insertamos datos
								emp.setNombre(" mario");
								emp.setApellido(" diaz");
								emp.setDni("854796321");
								emp.setEmail("202413576@cibertec.edu.pe");
								emp.setSexo("m");
								emp.setTelf("959961900");
								emp.setFechanac(fechasql);
								//invocamos el metodo de regstrar
								crud.registrarEmpleado(emp);	
		
								//*****************************************************
								
								//insertamos datos
										emp.setNombre(" Joel");
										emp.setApellido(" Enero");
										emp.setDni("74125896");
										emp.setEmail("85214698@cibertec.edu.pe");
										emp.setSexo("m");
										emp.setTelf("9514786321");
										emp.setFechanac(fechasql);
										//invocamos el metodo de regstrar
										crud.registrarEmpleado(emp);
										//*****************************************************
										
										//insertamos datos
												emp.setNombre(" Jorge");
												emp.setApellido(" Valencia");
												emp.setDni("78965412");
												emp.setEmail("32145687@cibertec.edu.pe");
												emp.setSexo("m");
												emp.setTelf("2587469");
												emp.setFechanac(fechasql);
												//invocamos el metodo de regstrar
												crud.registrarEmpleado(emp);
								*/
		
		//testeando el listado
		List<TblEmpleado> listaempleado = crud.listadoEmpleado();
		//aplicamos un bucle
		for(TblEmpleado lista:listaempleado){
			//imprimimos por pantalla
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		System.out.println(
				"nombre: "+ lista.getNombre()+" "+
				"apellido: "+ lista.getApellido()+" "+
				"dni: "+ lista.getDni()+" "+
				"email: "+ lista.getEmail()+" "+
				"sexo: "+ lista.getSexo()+" "+
				"telefono: "+ lista.getTelf()+" "+
			    "fecha nacimiento: " + sdf.format(lista.getFechanac())
	
				);
		
		}
		
		
	} //fin del metodo principal.....

} //fin de la clase....
