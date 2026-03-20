╔══════════════════════════════════════════════════╗
║                  KEYBOARD PIANO                  ║
╚══════════════════════════════════════════════════╝

# 🎹 KeySound Studio

> A keyboard-based piano application built using Java Swing that plays real-time sound when keys are pressed.

---

## ✨ Overview

KeySound Studio is a desktop application that transforms your keyboard into a mini piano.  
Each key is mapped to a sound file, allowing users to play notes instantly with visual feedback.

This project demonstrates modular Java design with UI, controller, and service layers.

---

## 🎯 Features

✅ Play piano sounds using keyboard keys  
✅ Real-time key press visualization  
✅ Sound ON / OFF toggle  
✅ Displays currently playing key  
✅ Tracks number of keys played  
✅ Clean and responsive UI  

---

## 🛠️ Tech Stack

- **Java**
- **Swing (GUI)**
- **Java Sound API**

---

## 🧱 Project Architecture

This project follows a modular structure:

+++++++++++++++++++++++++++++++++++++++++++++++

HOW TO COMPILE & RUN
─────────────────────
  javac Main.java
  java Main


FILES — WHAT EACH ONE DOES
───────────────────────────

  Main.java
  └─ Entry point. Only file with main().
     Just starts the app and opens the window.
     START READING HERE.

  Config.java
  └─ All settings in one place.
     Colors, key rows, window size, file path.
     If you want to change anything → change it here.

  MainWindow.java
  └─ Builds the full JFrame window.
     Puts header + keyboard + footer together.
     Wires up all the pieces.

  KeyboardPanel.java
  └─ Builds the grid of key buttons on screen.
     Reads key rows from Config and creates KeyButtons.
     Returns keyMap so KeyHandler can find buttons.

  KeyButton.java
  └─ One single piano key on screen.
     Draws itself (gradient, glow, pressed state).
     Has setPressed(true/false) for animation.

  KeyHandler.java
  └─ Listens for keyboard key press/release events.
     Finds the right KeyButton and animates it.
     Calls AudioPlayer to play the sound.
     Calls UIUpdater to update labels.

  AudioPlayer.java
  └─ Plays .wav sound files.
     Converts PCM_FLOAT → PCM_SIGNED if needed.
     Runs in background thread so GUI never freezes.

  UIUpdater.java
  └─ Updates all live labels when a key is pressed:
       - Note label (top right)
       - Play count
       - Status bar (bottom)
       - Recent keys panel


HOW THEY CONNECT
─────────────────
  Main
   └──► MainWindow
           ├──► KeyboardPanel  (builds KeyButton grid)
           ├──► KeyHandler     (keyboard listener)
           │       ├──► AudioPlayer  (plays sound)
           │       └──► UIUpdater   (updates labels)
           ├──► AudioPlayer    (set status label)
           └──► UIUpdater      (holds all labels)


CHANGE YOUR SOUND PATH
───────────────────────
  Open Config.java and change line:
    public static final String BASE_PATH = "U:\\key-sound-studio\\sound\\caps\\";
  to wherever your .wav files are.
  Note :- Keep the back word slush as it is
