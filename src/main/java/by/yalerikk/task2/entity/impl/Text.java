package by.yalerikk.task2.entity.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import java.util.List;

public class Text implements ProjectTextComponent {
    private List<Paragraph> paragraphs;

    public Text(List<Paragraph> paragraphs) {
        this.paragraphs = paragraphs;
    }

    public List<Paragraph> getParagraphs() {
        return paragraphs;
    }

    public void setParagraphs(List<Paragraph> paragraphs) {
        this.paragraphs = paragraphs;
    }

    @Override
    public String toOriginalText() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < paragraphs.size(); i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append(paragraphs.get(i).toOriginalText());
        }
        return sb.toString();
    }

    @Override
    public int getSymbolCount() {
        int count = 0;

        for (Paragraph p : paragraphs) {
            count += p.getSymbolCount();
        }

        return count;
    }
}
