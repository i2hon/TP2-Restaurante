package org.example;

import accesos.EnviarGmail;

public class FakeGmail implements EnviarGmail {

    private String destinatario;
    private String asunto;
    private String mensaje;

    @Override
    public void enviarEmail(String destinatario, String asunto, String mensaje) {
        this.mensaje = mensaje;
        this.asunto = asunto;
        this.destinatario = destinatario;

    }

    String cualDestinatario(){
        return destinatario;
    }
    String cualAsunto(){
        return asunto;
    }
    String cualMensaje(){
        return mensaje;
    }
}
