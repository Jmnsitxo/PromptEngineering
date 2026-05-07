package com.edu.prompteng.core;

import java.util.ArrayList;
import java.util.List;

public class PromptBuilder {
    private String role, context, instruction;
    private List<String> examples = new ArrayList<>();

    public PromptBuilder setRole(String role) { this.role = role; return this; }
    public PromptBuilder setContext(String context) { this.context = context; return this; }
    public PromptBuilder setInstruction(String instruction) { this.instruction = instruction; return this; }
    public PromptBuilder addExample(String input, String output) {
        this.examples.add("Input: " + input + "\nOutput: " + output);
        return this;
    }
    // Getters para que la estrategia lea los datos
    public String getRole() { return role; }
    public String getContext() { return context; }
    public String getInstruction() { return instruction; }
    public List<String> getExamples() { return examples; }
}