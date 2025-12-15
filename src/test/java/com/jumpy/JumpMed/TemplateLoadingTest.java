package com.jumpy.JumpMed;



import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TemplateLoadingTest {

    @Autowired
    private TemplateEngine templateEngine;

    @Test
    void shouldLoadWelcomeTemplate() {
        // Préparer le contexte avec des variables fictives
        Context context = new Context();
        context.setVariable("name", "TestUser");
        context.setVariable("loginlink", "http://localhost:4200/login");

        // Charger le template "welcome" (⚠️ sans .html)
        String htmlContent = templateEngine.process("welcome", context);

        // Vérifier que le contenu généré contient bien les variables
        assertThat(htmlContent).contains("TestUser");
        assertThat(htmlContent).contains("http://localhost:4200/login");
    }
}