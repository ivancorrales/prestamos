package es.fplumara.dam1.prestamos.app;

import es.fplumara.dam1.prestamos.csv.CSVMaterialImporter;
import es.fplumara.dam1.prestamos.csv.RegistroMaterialCsv;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.model.Portatil;
import es.fplumara.dam1.prestamos.model.Prestamo;
import es.fplumara.dam1.prestamos.model.Proyector;
import es.fplumara.dam1.prestamos.repository.MaterialRepositoryImpl;
import es.fplumara.dam1.prestamos.repository.PrestamoRepositoryImpl;
import es.fplumara.dam1.prestamos.repository.Repository;
import es.fplumara.dam1.prestamos.service.MaterialService;
import es.fplumara.dam1.prestamos.service.MaterialServiceImpl;
import es.fplumara.dam1.prestamos.service.PrestamoService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.apache.commons.io.function.IOConsumer.forEach;

/**
 * Main de ejemplo para demostrar el flujo mínimo del examen (sin menú complejo).
 * La idea es que este método ejecute una "demo" por consola.
 */
public class Main {

    public static void main(String[] args) {

        Repository <Material> materialRepository = new MaterialRepositoryImpl();
        Repository <Prestamo> prestamoRepository = new PrestamoRepositoryImpl();

        MaterialService materialService = new MaterialServiceImpl(materialRepository);
        PrestamoRepositoryImpl prestamoRepository1 = new PrestamoRepositoryImpl(materialRepository,prestamoRepository);

        CSVMaterialImporter csvMaterialImporter = new CSVMaterialImporter();
        List<RegistroMaterialCsv> registroMaterialCsvs = csvMaterialImporter.leer("C:\\Users\\AlonsoJVelardeBonifa\\prestamos\\data\\materiales.csv");
        for (RegistroMaterialCsv registroMaterialCsv : registroMaterialCsvs){
            if (registroMaterialCsv.tipo().equals());
            if ()





        }
        /*
         * FLUJO MÍNIMO OBLIGATORIO (lo que debe hacer tu main)
         *
         * 1) Crear repositorios en memoria
         *    - Crear MaterialRepositoryImpl (almacena materiales en memoria).
         *    - Crear PrestamoRepositoryImpl (almacena préstamos en memoria).
         *
         * 2) Crear servicios
         *    - Crear MaterialService usando el repositorio de materiales.
         *    - Crear PrestamoService usando el repositorio de materiales y el de préstamos.
         *
         * 3) Cargar materiales desde CSV (código proporcionado)
         *    - Usar CsvMaterialImporter para leer "materiales.csv".
         *    - El importer devuelve registros (por ejemplo RegistroMaterialCsv).
         *    - Convertir cada registro a tu modelo:
         *        - Si tipo == "PORTATIL" -> crear Portatil (extra = ramGB)
         *        - Si tipo == "PROYECTOR" -> crear Proyector (extra = lumens)
         *      (aplicando estado y etiquetas)
         *    - Registrar cada Material llamando a MaterialService.registrarMaterial(...)
         *
         * 4) Crear un préstamo
         *    - Elegir un id de material existente (por ejemplo "M001").
         *    - Llamar a PrestamoService.crearPrestamo("M001", "Nombre Profesor", fecha)
         *    - Comprobar que el material pasa a estado PRESTADO
         */
        Material materialId = "M001";


        /*
         *
         * 5) Listar por consola
         *    - Imprimir todos los materiales (MaterialService.listar()) mostrando: id, nombre, estado, tipo.
         *    - Imprimir todos los préstamos (PrestamoService.listarPrestamos()) mostrando: id, idMaterial, profesor, fecha.
         */

            MaterialService.listar().add(Material)forEach(System.out.println();
            PrestamoService.listarPrestamos(Prestamo)forEach(System.out.println();
         /*
         *
         * 6) Devolver el material
         *    - Llamar a PrestamoService.devolverMaterial("M001")
         *    - Comprobar que vuelve a estado DISPONIBLE
         */
        PrestamoService prestamoService = "M001";
        prestamoService.devolverMaterial(materialId);
        System.out.println(material.getEstado());

        /*

         * 7) Exportar a CSV (código proporcionado)
         *    - Convertir tu lista de Material a la estructura que pida el exporter (por ejemplo RegistroMaterialCsv).
         *    - Usar CsvMaterialExporter para escribir "salida_materiales.csv".
         */
        List<Material> materialList = materialService.listar();
        List<RegistroMaterialCsv> registroMaterialCsvListSalida = new ArrayList<>();
        for (Material m : materialList){
            RegistroMaterialCsv registroMaterialCsvSalida;
            if (m.getTipo().equalsIgnoreCase("PORTATIL")){
                Portatil p = (Portatil) m;
                registroMaterialCsvSalida = new RegistroMaterialCsv(m.getTipo(),m.getId(), m.getNombre(), m.getEstado().toString(), p.ramGB)
            } else
                Proyector p = (Proyector) m;
                registroMaterialCsvSalida = new RegistroMaterialCsv(m.getTipo,.getId(), m.getNombre(), m.getEstado().toString(), p.lumens, m.getEtiquetas())
        }
        /*
         * Nota:
         * - No hace falta interfaz, ni menú, ni pedir datos por teclado: valores fijos y salida por consola es suficiente.
         */
    }
}