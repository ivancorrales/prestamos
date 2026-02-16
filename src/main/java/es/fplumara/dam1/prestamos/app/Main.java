package es.fplumara.dam1.prestamos.app;

import es.fplumara.dam1.prestamos.csv.CSVMaterialExporter;
import es.fplumara.dam1.prestamos.csv.CSVMaterialImporter;
import es.fplumara.dam1.prestamos.csv.RegistroMaterialCsv;
import es.fplumara.dam1.prestamos.model.EstadoMaterial;
import es.fplumara.dam1.prestamos.model.Material;
import es.fplumara.dam1.prestamos.model.Portatil;
import es.fplumara.dam1.prestamos.model.Proyector;
import es.fplumara.dam1.prestamos.repository.MaterialRepositoryImpl;
import es.fplumara.dam1.prestamos.repository.PrestamoRepositoryImpl;
import es.fplumara.dam1.prestamos.service.MaterialService;
import es.fplumara.dam1.prestamos.service.PrestamoService;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Main de ejemplo para demostrar el flujo mínimo del examen (sin menú complejo).
 * La idea es que este método ejecute una "demo" por consola.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Examen DAM1 - Préstamo de Material (Java 21)");

                // 1) Crear repositorios
                MaterialRepositoryImpl materialRepo = new MaterialRepositoryImpl();
                PrestamoRepositoryImpl prestamoRepo = new PrestamoRepositoryImpl();

                // 2) Crear servicios
                MaterialService materialService = new MaterialService(materialRepo);
                PrestamoService prestamoService = new PrestamoService(materialRepo, prestamoRepo);

                // 3) Cargar materiales desde CSV
                CSVMaterialImporter importer = new CSVMaterialImporter();
                List<RegistroMaterialCsv> registros = importer.leer("data/materiales.csv");

                for (RegistroMaterialCsv f : registros) {
                    Material m;
                    Set<String> etiquetas = f.etiquetas() != null ? f.etiquetas() : new HashSet<>();
                    if ("PORTATIL".equals(f.tipo())) {
                        m = new Portatil(f.id(), f.nombre(), EstadoMaterial.valueOf(f.estado()), etiquetas, f.extra());
                    } else {
                        m = new Proyector(f.id(), f.nombre(), EstadoMaterial.valueOf(f.estado()), etiquetas, f.extra());
                    }
                    materialService.registrarMaterial(m);
                }

                // 4) Crear un préstamo
                String idMaterialPrestamo = "M001"; // it should exost in CSV
                String profesor = "Profesor X";
                prestamoService.crearPrestamo(idMaterialPrestamo, profesor, LocalDate.now());

                // 5) Listar materiales
                System.out.println("** Lista de materiales **");
                for (Material m : materialService.listar()) {
                    System.out.println(m.getId() + m.getNombre()  + m.getEstado() + m.getTipo());
                }

                // Listar préstamos
                System.out.println("** Lista de prestamos **");
                for (var p : prestamoService.listarPrestamos()) {
                    System.out.println(p.getId()+ p.getIdMaterial() + p.getProfesor() + p.getFecha());
                }

                // 6) Devolver el material
                prestamoService.devolverMaterial(idMaterialPrestamo);

                // 7) Exportar a CSV
                CSVMaterialExporter exporter = new CSVMaterialExporter();
                List<RegistroMaterialCsv> exportList = materialService.listar().stream().map(m -> {
                    int extra = 0;
                    if (m instanceof Portatil portatil) extra = portatil.getRamGB();
                    else if (m instanceof Proyector proyector) extra = proyector.getLumens();

                    return new RegistroMaterialCsv(
                            m.getTipo(),
                            m.getId(),
                            m.getNombre(),
                            m.getEstado().name(),
                            extra,
                            m.getEtiquetas()
                    );
                }).toList();

                exporter.escribir("data/salida_materiales.csv", exportList);

                System.out.println("Proceso completado. CSV exportado.");
            }
        }