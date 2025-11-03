package com.example.Logik;

import com.example.Data.Kandidater;

import java.util.List;

// Interface Kandidatfiletr är mallen till alla fiterklassarna
// alltså måste alla kallser med namnet filetr innehålla det som finns här
public interface KandidatFilter {

    // vad alla klasserna ska göra
        List<Kandidater> filtrera(List<Kandidater> kandidater);
    }

