package com.emsa.workflow;


import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class CalculateBalance implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) throws Exception {

        // Variables obtenidas del proceso
        Double valorTotal = (Double) execution.getVariable("ValorTotal");
        Double valorPagado = (Double) execution.getVariable("ValorPagado");

        if (valorTotal == null || valorPagado == null) {
            throw new RuntimeException("Las variables ValorTotal y ValorPagado deben existir en el proceso");
        }

        double saldo = valorPagado - valorTotal;

        String estadoPago;

        if (saldo > 0) {
            estadoPago = "Saldo a favor";
        } else if (saldo < 0) {
            estadoPago = "Saldo faltante";
        } else {
            estadoPago = "Completo";
        }

        // Guardar variables en el proceso
        execution.setVariable("estadoPago", estadoPago);
        execution.setVariable("saldoCliente", Math.abs(saldo));
    }
}
