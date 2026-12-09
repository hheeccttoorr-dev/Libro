Los métodos equals() y hashCode() permiten definir cómo se comparan los objetos.

•	equals() permite comprobar si dos objetos tienen el mismo contenido.

•	hashCode() genera un código numérico asociado al objeto. Se utiliza en colecciones como HashSet, que evita elementos duplicados, y HashMap, que permite almacenar información asociada a una clave.

•	Cuando sobrescribimos equals(), también debemos sobrescribir hashCode(), ya que ambos métodos deben ser coherentes.

Crea la clase Libro con los atributos titulo, autor y anio.

-	Sobrescribe el método toString() para mostrar la información del libro.
  
-	Sobrescribe los métodos equals() y hashCode()
-	
Clase de prueba: TestLibro.
En la clase TestLibro, realiza las siguientes operaciones:
•	Crea dos objetos Libro con los mismos datos.

•	Compara ambos objetos utilizando == y equals().

•	Comprueba que equals(null) devuelve false.

•	Comprueba que equals() con un objeto de tipo String devuelve false.

•	Comprueba que libro1.equals(libro1) devuelve true.

Importante: Añade comentarios en el código para explicar las diferencias entre == y equals(), explicando también la utilidad de hashCode().
