
static void imprimeInfo(Object obj) {
	
	if (obj instanceof Empleado emp) {
		//Empleado emp = (Empleado) obj;
		IO.println(emp);	
	} else if (obj instanceof Estudiante est) {
		// Estudiante est = (Estudiante) obj;
		IO.println(est);
	} else
		IO.print("El objeto recibido es invalido");
}

void main() {
		Estudiante estudiante1 = new Estudiante("Ana", "García", "López", Genero.MUJER, Facultad.MEDICINA);
		Estudiante estudiante2 = new Estudiante("Luis", "Pérez", "Sánchez", Genero.HOMBRE, Facultad.INFORMATICA);
		Estudiante estudiante3 = new Estudiante("Alex", "Martín", "Ruiz", Genero.OTRO, Facultad.INGENIERIA);

		Empleado empleado1 = new Empleado("María", "Torres", "Díaz", Dpto.RRHH, estudiante1);
		Empleado empleado2 = new Empleado("Javier", "Gómez", "Moreno", Dpto.INFORMATICA, estudiante2);
		Empleado empleado3 = new Empleado("Sam", "Navarro", "Castro", Dpto.CONTABILIDAD, estudiante3);

		imprimeInfo(estudiante1);
		imprimeInfo(empleado1);
	}
