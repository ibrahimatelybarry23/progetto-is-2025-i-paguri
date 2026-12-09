package it.unive.ipaguri.consultazione;

import it.unive.ipaguri.model.Report;

/** Assistente LLM locale, opzionale (RF-31, priorita' Bassa; sviluppo futuro). */
public interface AssistenteLLMLocale {
    String generaSintesi(Report datiReport); // RF-31 / UC13
}
