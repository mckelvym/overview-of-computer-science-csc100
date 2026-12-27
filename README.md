# Overview of Computer Science (CSC 100)

## About

Scratch work and experiments, mostly in Java, from Overview of Computer Science (CSC 100) at Louisiana Tech in the Fall of 2004.

## Context

Most of this code was written during the class, not for it. The code tries out Java features: Swing and AWT windows, applets, threads, sockets, file input and output, and sorting.

- Each folder name starts with the date of the work and a short topic.
- Some folders hold example code from mindprod.com. Refer to [Credits](#credits).
- [`littleapplet_(java)`](2005_08_29_littleapplet_%28java%29/) is from August 2005. It is a later experiment.
- The [`networking_files_(recovered_in_cs)`](2004_11_06_-_networking_files_%28recovered_in_cs%29/) folder is a router simulation from a lab machine.
- The makefiles were added in 2008, to build some of the programs on Linux.

## Build and run

Most folders have no makefile. To run a program in a folder:

1. Go to the folder.
2. Type `javac *.java` to compile the files.
3. Type `java <Name>`, where `<Name>` is the class that has the `main` method.

The mindprod.com examples use packages, for example `com.mindprod.primes`. Compile them from the folder that contains `com`.

Nine folders have a makefile. There are two types:

- [`digitalclock_(threads)`](2004_10_11_-_digitalclock_%28threads%29/makefile) and [`mcs`](2004_10_13_-_mcs/makefile) use `javac` and `jar`. `make` compiles the classes, makes a JAR file, and writes a shell script that runs the program.
- The other seven use `gcj` to compile the Java files to native programs.

## Known limitations

- `gcj` is not in GCC 7 and later. The seven `gcj` makefiles do not work with a current compiler.
- The `mcs` makefile expects one `main` method, but the folder has seven.
- With `javac` 17, the files in 18 folders do not compile. Some are incomplete, and some use code that `javac` 17 does not accept:

  - [`radix_(unfinished)`](2004_09_13_-_radix_%28unfinished%29/)
  - [`text_reverse_(copying_and_pasting,_string_reversal,_tooltip_text)`](2004_10_04_-_text_reverse_%28copying_and_pasting,_string_reversal,_tooltip_text%29/)
  - [`forfun_(jslider,_basicarrowbutton,_bevelborder)`](2004_10_07_-_forfun_%28jslider,_basicarrowbutton,_bevelborder%29/)
  - [`helloagainapplet,_colorboxes_(applet),_centered_(applet)`](2004_10_10_-_helloagainapplet,_colorboxes_%28applet%29,_centered_%28applet%29/)
  - [`passwordgen`](2004_10_11_-_passwordgen/)
  - [`sorted11_(merge_sort)`](2004_10_11_-_sorted11_%28merge_sort%29/)
  - [`mcs`](2004_10_13_-_mcs/)
  - [`bookmarkbuttons`](2004_10_17_-_bookmarkbuttons/)
  - [`cardlayoutapp`](2004_10_17_-_cardlayoutapp/)
  - [`textarea_(scrollbars,_menubars,_checkboxmenuitem,_dialogs,_filechoosers,_filedialogs)`](2004_10_17_-_textarea_%28scrollbars,_menubars,_checkboxmenuitem,_dialogs,_filechoosers,_filedialogs%29/)
  - [`bookmarkbuttons(cont)`](2004_10_20_-_bookmarkbuttons%28cont%29/)
  - [`sockets_and_other_business`](2004_10_26_-_sockets_and_other_business/)
  - [`get_image_dimensions`](2004_11_05_-_get_image_dimensions/)
  - [`networking_files_(recovered_in_cs)`](2004_11_06_-_networking_files_%28recovered_in_cs%29/)
  - [`threadfactory`](2004_11_09_-_threadfactory/)
  - [`keylogger_(non-functional)`](2004_11_10_-_keylogger_%28non-functional%29/)
  - [`multicastsockets`](2004_11_16_-_multicastsockets/)
  - [`binary,_decimal,_hexidecimal_converter`](2004_11_17_-_binary,_decimal,_hexidecimal_converter/)

## Credits

- Roedy Green of Canadian Mind Products ([mindprod.com](https://mindprod.com)) wrote the code in the `com/mindprod` folders. His files also credit Eric van Bezooijen (`QuickSort`) and Lanny Ripple (`ShellSort`).
- The author of the router simulation in [`networking_files_(recovered_in_cs)`](2004_11_06_-_networking_files_%28recovered_in_cs%29/) is not known.
