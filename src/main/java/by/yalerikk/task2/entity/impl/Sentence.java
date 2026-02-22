package by.yalerikk.task2.entity.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;

import java.util.List;

public class Sentence implements ProjectTextComponent {
    private List<Lexeme> lexemes;

    public Sentence(List<Lexeme> lexemes) {
        this.lexemes = lexemes;
    }

    public List<Lexeme> getLexemes() {
        return lexemes;
    }

    public void setLexemes(List<Lexeme> lexemes) {
        this.lexemes = lexemes;
    }

    @Override
    public String toOriginalText() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lexemes.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(lexemes.get(i).toOriginalText());
        }
        return sb.toString();
    }

    @Override
    public int getSymbolCount() {
        int count = 0;

        for (Lexeme p : lexemes) {
            count += p.getSymbolCount();
        }

        return count;
    }
}
