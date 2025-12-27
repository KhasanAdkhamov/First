package com.khas.lesson12.beatboxPlayer;

import javax.sound.midi.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Beatbox {
    JPanel mainpanel;
    ArrayList<JCheckBox> checkBoxList;  //мы храним флажки в массиве
    JFrame frame;
    Sequencer sequencer;
    Sequence sequence;
    Track track;

    //Это названия инструментов ввиде строкового Масива,
    // предназначенные для создания меток вм
    // пользовательском интерфейсе (на каждый ряд
    String[] instrumentsNames = {"Bass Drum", "Closed Hi-Hat" , "Open Hi-Hat",
            "Acoustic Snare", "Crash Cymbal", "Hand Clap", "High Tom",
            "Hi Bongo", "Maracas", "Whistle", "Low Conga", "Cowbell",
            "Vibraslap", "Low-mid Tom", "High Agogo",
            "Open Hi Conga"};

    //эти числа представляют собой фактические барабанные клавиши.
    // Канал барабана - это что-то вроде фортепиано, только каждая
    //лавиша на нем - отдельный барабан.
    //номер 35 это клавиша для Bass Drum, а 42 для Closed Hi-Hat и т.д
    int[] instruments = {35, 42, 46, 38, 49,39,50, 60, 70, 72, 64, 56, 58, 47, 67, 63};

    public static void main(String[] args) {
        Beatbox beatbox = new Beatbox();
        beatbox.buildGui();
    }

    public void buildGui() {
        frame = new JFrame("Cyber Beatbox");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BorderLayout layout = new BorderLayout();
        JPanel background = new JPanel(layout);
        //Пустая граница позволяет создать поля между краями
        // панели и местом размещения компонентов.
        background.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        checkBoxList = new ArrayList<>();
        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        JButton start = new JButton("start");
        start.addActionListener(new MyStartListener());
        buttonBox.add(start);
        JButton stop = new JButton("stop");
        stop.addActionListener(new MyStopListener());
        buttonBox.add(stop);
        JButton upTempo = new JButton("up tempo");
        buttonBox.add(upTempo);
        JButton downTempo = new JButton("down tempo");
        buttonBox.add(downTempo);
        Box nameBox = new Box(BoxLayout.Y_AXIS);
        for (int i = 0; i < 16; i++) {
            nameBox.add(new Label(instrumentsNames[i]));
        }
        background.add(BorderLayout.WEST, nameBox);
        background.add(BorderLayout.EAST, buttonBox);
        frame.getContentPane().add(background);
        GridLayout grid = new GridLayout(16, 16);
        grid.setHgap(2);
        grid.setVgap(1);
        mainpanel = new JPanel(grid);
        background.add(BorderLayout.CENTER, mainpanel);
        //создаем флажки и присваиваем им значения
        // false(чтобы они не были установлены)
        //а затем добавляем их в массив Arraylist на панель
        for (int i = 0; i < 256; i++) {
            JCheckBox c = new JCheckBox();
            c.setSelected(false);
            checkBoxList.add(c);
            mainpanel.add(c);
        }
        setUpMidi();
        frame.setBounds(50, 50, 300, 300);
        frame.pack();
        frame.setVisible(true);
    }

    public void setUpMidi() {
        try {
            sequencer = MidiSystem.getSequencer();
            sequencer.open();
            sequence = new Sequence(Sequence.PPQ, 4);
            track = sequence.createTrack();
            sequencer.setTempoInBPM(120);
        } catch (Exception e) {}
    }

    public void buildTrackAndStart() {
        //Создаем Масив из 16 элементов,
        // чтобы хранить значения для каждого инструмента,
        // на все 16 тактов
        int[] trackList = null;
        sequence.deleteTrack(track);
        track = sequence.createTrack();
        for (int i = 0; i < 16; i++) {
            int key = instruments[i];

            for(int j = 0; j < 16; j++) {
                JCheckBox jc = (JCheckBox) checkBoxList.get(j + (16 * i));
                if(jc.isSelected()) {
                    trackList[j] = key;
                } else {
                    trackList[j] = 0;
                }
            }
            makeTracks(trackList);
            track.add(midiEvent(176, 1, 127, 0, 16));
        }
        track.add(midiEvent(192, 9, 1, 0, 15));
        try {
            sequencer.setSequence(sequence);
            sequencer.setLoopCount(sequencer.LOOP_CONTINUOUSLY);
            sequencer.start();
            sequencer.setTempoInBPM(120);
        }catch (Exception e) {}
    }

    public class MyStartListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            buildTrackAndStart();
        }
    }

    public class MyStopListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            sequencer.stop();
        }
    }

    public void makeTracks(int[] list) {
        for (int i = 0; i < 16; i++) {
            int key = list[i];
            if(key != 0) {
                track.add(midiEvent(144, 9, key, 100, i));
                track.add(midiEvent(128, 9, key, 100, i+1));
            }
        }
    }

    public MidiEvent midiEvent(int comd, int ch, int one, int two, int tick) {
        MidiEvent event = null;
        try {
            ShortMessage a = new ShortMessage();
            a.setMessage(comd, ch, one, two);
            event = new MidiEvent(a, tick);
        } catch (Exception e) {}
        return event;
    }
}
