package com.islamicquiz.models;

import java.util.ArrayList;
import java.util.List;

public class QuestionBank {

    public static List<Question> getQuestions(String category) {
        List<Question> list = new ArrayList<>();

        switch (category) {
            case "prophets":
                list.add(new Question("Who was the first prophet in Islam?", new String[]{"Muhammad (PBUH)","Adam","Musa (Moses)","Isa (Jesus)"}, 1));
                list.add(new Question("Which prophet built the Ark?", new String[]{"Nuh (Noah)","Ibrahim (Abraham)","Musa (Moses)","Yusuf (Joseph)"}, 0));
                break;

            case "pillars":
                list.add(new Question("How many pillars of Islam are there?", new String[]{"4","5","6","3"}, 1));
                list.add(new Question("Which pillar is fasting during Ramadan?", new String[]{"Zakat","Salah","Sawm","Hajj"}, 2));
                break;

            case "quran":
                list.add(new Question("Which book is revealed to Prophet Muhammad (PBUH)?", new String[]{"Bible","Torah","Quran","Zabur"}, 2));
                list.add(new Question("How many chapters (Surahs) are in the Quran?", new String[]{"114","99","150","120"}, 0));
                break;

            default:
                list.add(new Question("No questions available for this category.", new String[]{"", "", "", ""}, 0));
        }

        return list;
    }
}
