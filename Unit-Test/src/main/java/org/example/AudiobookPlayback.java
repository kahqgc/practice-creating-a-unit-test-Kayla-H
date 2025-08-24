package org.example;

public class AudiobookPlayback {
    public static String audiobookPlayback(int totalChapters) {
        int chapter = 1;
        StringBuilder playback = new StringBuilder();

        while (chapter <= totalChapters) {
            playback.append("Playing chapter ").append(chapter).append("\n");
            chapter++;
        }
        return playback.toString().trim();
    }
}
