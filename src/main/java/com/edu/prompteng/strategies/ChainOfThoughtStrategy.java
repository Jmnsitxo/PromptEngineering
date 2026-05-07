package com.edu.prompteng.strategies;

import com.edu.prompteng.core.PromptBuilder;
import com.edu.prompteng.core.PromptStrategy;

public class ChainOfThoughtStrategy implements PromptStrategy {
    @Override
    public String definirEstructuraPrompt(PromptBuilder builder) {
        return """
               ROL: %s
               CONTEXTO: %s
               TAREA: %s
               IMPORTANTE: Pensemos paso a paso para llegar a la solución técnica.
               """.formatted(builder.getRole(), builder.getContext(), builder.getInstruction());
    }
}
