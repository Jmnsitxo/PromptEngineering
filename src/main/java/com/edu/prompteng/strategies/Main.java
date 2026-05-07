package com.edu.prompteng.strategies;

import com.edu.prompteng.core.PromptBuilder;
import com.edu.prompteng.core.PromptStrategy;
import com.edu.prompteng.strategies.ChainOfThoughtStrategy;

public class Main {
    public static void main(String[] args) {
        PromptBuilder builder = new PromptBuilder()
                .setRole("Senior Java Developer")
                .setContext("Arquitectura de Microservicios")
                .setInstruction("Explica el patrón Circuit Breaker");

        // El sistema cambia el comportamiento cambiando la estrategia, no el código base
        PromptStrategy estrategia = new ChainOfThoughtStrategy();
        System.out.println(estrategia.definirEstructuraPrompt(builder));
    }
}
