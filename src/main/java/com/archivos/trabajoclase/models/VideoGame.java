/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.archivos.trabajoclase.models;

import java.util.UUID;

/**
 *
 * @author krmushin
 */
//#Getter
//#Setter

public class VideoGame {

    private final UUID id;
    private final String title;

    private int hoursPlayed;
    private boolean completed;

    public VideoGame(UUID id, String title, int hoursPlayed, boolean completed) {
        this.id = id;
        this.title = title;
        this.hoursPlayed = hoursPlayed;
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "VideoGame{" + "id=" + id + ", title=" + title + ", hoursPlayed=" + hoursPlayed + ", completed=" + completed + '}';
    }
    
    
    
    
}
