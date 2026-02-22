package by.yalerikk.task2.entity.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;

import java.util.List;

public class Paragraph implements ProjectTextComponent {
    private List<Sentence> sentences;

    public Paragraph(List<Sentence> sentences) {
        this.sentences = sentences;
    }

    public List<Sentence> getSentences() {
        return sentences;
    }

    public void setSentences(List<Sentence> sentences) {
        this.sentences = sentences;
    }

    @Override
    public String toOriginalText() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sentences.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(sentences.get(i).toOriginalText());
        }
        return sb.toString();
    }

    @Override
    public int getSymbolCount() {
        int count = 0;

        for (Sentence p : sentences) {
            count += p.getSymbolCount();
        }

        return count;
    }
}
