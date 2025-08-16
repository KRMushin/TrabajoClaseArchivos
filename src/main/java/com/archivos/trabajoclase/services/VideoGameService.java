/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.archivos.trabajoclase.services;

import com.archivos.trabajoclase.models.VideoGame;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author krmushin
 */
public class VideoGameService {
    
    private List<VideoGame> videoGames;
    private final String filePath;

    public VideoGameService(String filePath) {
        this.filePath = filePath + File.pathSeparator + "list.ar";
        this.videoGames = new ArrayList<>();
    }
    
    public void savedInFile(){
    
        try (ObjectOutputStream object = new ObjectOutputStream(new FileOutputStream(filePath))){
             object.writeObject(this.videoGames);
        } catch (Exception e) {
            System.out.println("NO SE PUDO GUARDAR EL VIDEOGAME");
        }
    }
    
    private List<VideoGame> returnVideoGameList(Object object){
        if (!(object instanceof List<?>)) return null;
        final List<?> list = (List<?>) object;

    }
    
    private void loadData(){
        final File file = new File(filePath);
        if (!file.exists()) {
            return;
        }
        
        try (ObjectInputStream inputStream = new ObjectInputStream(file)){
            final Object object = inputStream.readObject();
                    
        } catch (Exception e) {
        }
    }
}
