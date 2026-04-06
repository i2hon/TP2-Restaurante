package org.example;


import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class RegistroPagoArchivo implements RegistrarPagos{

    @Override
    public void registrarPago(LocalDate fecha, double total) {
        try {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String texto = fecha.format(formato) + " || " + total + System.lineSeparator();
            Files.writeString(
                    Paths.get("pagos.txt"),
                    texto,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        }
        catch (Exception e){
            throw new RuntimeException("Error al guardar el pago: ", e);
        }
    }
}
