import accidentes.*;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void menu() {
        System.out.println("*******Carros la central*******");
        System.out.println("1. Ingresar un carro");
        System.out.println("2. Ingresar una marca ");
        System.out.println("3. Ingresar un dueño");
        System.out.println("4. Ingresar un incidente");
        System.out.println("5. Listar Marcas");
        System.out.println("6. Listar incidentes");
        System.out.println("7. Listar carros");
        System.out.println("8. Listar dueños");
        System.out.println("9. Marca mas vendida");
        System.out.println("10. Marca de carros con mas incidentes");
        System.out.println("11. Pais de origen mas comun y cuantos incidentes tiene");
        System.out.println("12. Incidentes de cada dueño");
        System.out.println("13. Ingresar comentario");
        System.out.println("14. Salir");

    }

    public static void main(String[] args) {
        ArrayList<Marca> marcas = new ArrayList<Marca>();
        ArrayList<Incidente> incidentes = new ArrayList<Incidente>();
        ArrayList<Carro> carros = new ArrayList<Carro>();
        ArrayList<Dueno> duenos = new ArrayList<>();
        ArrayList<Comentario> comentarios = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        int opc = 0;
        menu();
        opc = Integer.parseInt(sc.nextLine());
        boolean salir = false;
        while (!salir) {
            switch (opc) {
                case 1:
                    System.out.println("Ingrese la placa del carro");
                    String placa = sc.nextLine();
                    System.out.println("Ingrese el modelo del carro");
                    String modelo = sc.nextLine();
                    System.out.println("Ingrese el año del carro");
                    int anioLanzamiento = Integer.parseInt(sc.nextLine());
                    Carro carro = new Carro(placa, modelo, anioLanzamiento);
                    carros.add(carro);
                    break;
                case 2:
                    System.out.println("Ingrese el codigo de la Marca del carro");
                    long codigo = Long.parseLong(sc.nextLine());
                    boolean duplicado = false;
                    for (int i = 0; i < marcas.size(); i++) {
                        if (marcas.get(i).getId() == codigo) {
                            duplicado = true;
                        }
                    }
                    if (duplicado) {
                        System.out.println("Marca ya existe");
                        break;

                    }
                    System.out.println("Ingrese el nombre de la marca del carro");
                    String nombreMarca = sc.nextLine();
                    System.out.println("Ingrese el pais de la marca del carro");
                    String pais = sc.nextLine();
                    Marca marca = new Marca(codigo, nombreMarca, pais);
                    marcas.add(marca);
                    break;
                case 3:
                    System.out.println("Ingrese la cedula");
                    long cedula = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese el nombre del dueno");
                    String nombreDueno = sc.nextLine();
                    System.out.println("Ingrese el apellido del dueno");
                    String apellidoDueno = sc.nextLine();
                    System.out.println("Ingrese el telefono del dueno");
                    String telefonoDueno = sc.nextLine();
                    Dueno dueno = new Dueno(cedula,nombreDueno, apellidoDueno, telefonoDueno);
                    duenos.add(dueno);
                    break;
                case 4:
                    System.out.println("Ingrese el codigo del incidente");
                    long codigoIncidente = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese el tipo de incidente");
                    String tipoIncidente = sc.nextLine();
                    System.out.println("Ingrese la fecha del incidente");
                    String fechaIncidente = sc.nextLine();
                    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                    try {
                        sdf = new SimpleDateFormat("dd/MM/yyyy");
                        sdf.setLenient(false);
                        Date fecha = sdf.parse(fechaIncidente);
                    } catch (ParseException e) {
                        System.out.println("Ingrese una fecha valida");
                    }


                    System.out.println("Ingrese el telefono");
                    String telefonoIncidente = sc.nextLine();
                    Incidente incidente = new Incidente(codigoIncidente,telefonoIncidente,fechaIncidente,telefonoIncidente);
                    incidentes.add(incidente);
                    break;
                case 5:
                    if (marcas.isEmpty()) {
                        System.out.println("Marca no existe");

                        for (int i = 0; i < marcas.size(); i++) {
                            System.out.println("Marca " + marcas.get(i).getNombre() + "Codigo " + marcas.get(i).getId() + " Pais " + marcas.get(i).getPais());
                        }
                    }
                    break;
                case 6:
                    if (incidentes.isEmpty()) {
                        System.out.println("No existen incidentes");
                        for (int i = 0; i < incidentes.size(); i++) {
                            System.out.println("Codigo "+ incidentes.get(i).getCodigo() + "Tipo incidente " + incidentes.get(i).getTipoIncidente() + "Fecha incidente" + incidentes.get(i).getFechaIncidente());

                        }
                    }
                    break;
                case 7:
                    if (carros.isEmpty()) {
                        System.out.println("No existen carros");
                        for (int i = 0; i < carros.size(); i++) {
                            System.out.println( "Placa " + carros.get(i).getPlaca()+ " Modelo" + carros.get(i).getModelo()+ " Año" +carros.get(i).getAnioLanzamiento());
                        }
                    }
                    break;

                case 8:
                    if (duenos.isEmpty()) {
                        System.out.println("No existen duenos");
                        for (int i = 0; i < duenos.size(); i++) {
                            System.out.println("Cedula " + duenos.get(i).getCedula() + " Nombre "+ duenos.get(i).getNombre() + " Apellido " + duenos.get(i).getApellido());
                        }
                    }
                    break;
                case 9:
                    String top = "";
                    int max = 0;

                    for (int i = 0; i < marcas.size(); i++) {
                        int contador = 0;
                        for (int j = 0; j < carros.size(); j++) {
                            if (carros.get(j).getMarca() != null &&
                                    carros.get(j).getMarca().getId() == marcas.get(i).getId()) {
                                contador++;
                            }
                        }
                        if (contador > max) {
                            max = contador;
                            top = marcas.get(i).getNombre();
                        }
                    }

                    if (max == 0) {
                        System.out.println("No hay carros registrados.");
                    } else {
                        System.out.println("Marca más vendida: " + top + " (" + max + ")");
                    }
                    break;
                case 10:
                    int cantIncidentes = 0;
                    Marca masIncidente = null;
                    for (int i = 0; i < marcas.size(); i++) {
                        int contador = 0;
                        for (int j = 0; j < incidentes.size(); j++) {
                            Incidente inc = incidentes.get(j);

                            if (inc.getCarro() != null &&
                                    inc.getCarro().getMarca() != null &&
                                    inc.getCarro().getMarca().getId() == marcas.get(i).getId()) {
                                contador++;
                            }
                            if (contador > cantIncidentes) {
                                cantIncidentes = contador;
                                masIncidente = marcas.get(i);

                            }if (masIncidente != null) {
                                System.out.println(" La marca con más incidentes registrada es: " +
                                        masIncidente.getNombre() + " con " +
                                        cantIncidentes + " incidentes.");
                            } else {
                                System.out.println("No hay datos suficientes para calcular la marca con más incidentes.");
                            }
                        } break;
                    }
                case 11:
                    String paisTop= "";
                    int maxi = 0;
                    for (int i = 0; i < marcas.size(); i++) {
                        int contador = 0;
                        pais = marcas.get(i).getPais();
                        for (int j = 0; j < carros.size(); j++) {
                            if (carros.get(j).getMarca() != null &&
                                    carros.get(j).getMarca().getPais().equalsIgnoreCase(pais)) {
                                contador++;
                            }

                        }
                        if (contador > maxi) {
                            maxi = contador;
                            paisTop = pais;

                        }
                    }
                    if (maxi == 0) {
                        System.out.println("No hay carros registrados.");
                    } else {
                        System.out.println(" Pais mas comun " + paisTop + " (" + maxi + " carros)");
                    }
                    break;

                case 12:
                    if (duenos.isEmpty()) {
                        System.out.println("No existen dueños");
                        for (int i = 0; i < duenos.size(); i++) {
                            System.out.println("Dueño "+ duenos.get(i).getNombre()+ " " + duenos.get(i).getApellido()+ " "+ duenos.get(i).getCedula());
                            if ( duenos.get(i).mostrarIncidentes()== null || duenos.get(i).mostrarIncidentes().isEmpty() ) {
                                System.out.println("No hay incidentes registrados.");

                            } else {
                                System.out.println(duenos.get(i).mostrarIncidentes());
                            }


                        }
                    }
                    break;
                case 13:
                    if (carros.isEmpty()) {
                        System.out.println("No hay carros registrados.");
                        break;
                    }

                    System.out.print("ID del comentario: ");
                    long idComentario = Long.parseLong(sc.nextLine());

                    System.out.print("Descripción: ");
                    String descripcion = sc.nextLine();

                    Date fecha = new Date();


                    System.out.print("Placa del carro: ");
                    placa = sc.nextLine();
                    Carro carroEncontrado = null;
                    for (Carro c : carros) {
                        if (c.getPlaca().equalsIgnoreCase(placa)) {
                            carroEncontrado = c;
                            break;
                        }
                    }

                    if (carroEncontrado == null) {
                        System.out.println("El carro no existe.");
                    } else {
                        Comentario com = new Comentario();
                        com.setId(idComentario);
                        com.setDescripcion(descripcion);
                        com.setFechaComentario(fecha);
                        com.setCarro(carroEncontrado);

                        comentarios.add(com);
                        System.out.println(" Comentario agregado al carro de placa " + placa);
                    }
                    break;

                case 14:
                    salir = true;
                    System.out.println("La verdad oculta");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opcion no vailda");
                    System.out.println("No sabes");
                    break;

            }
            menu();
            opc  = Integer.parseInt(sc.nextLine());

        }

    }
}

