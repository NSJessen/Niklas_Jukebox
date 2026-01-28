package com.example.jukebox;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class JukeboxModel {

    private final ObservableList<Song> songs = FXCollections.observableArrayList();

    public ObservableList<Song> getSongs(){
        return songs;
    }

    public void addSong(Song song){
        songs.add(song);
    }

    public void removeSong(Song song) {
        songs.remove(song);
    }
}
