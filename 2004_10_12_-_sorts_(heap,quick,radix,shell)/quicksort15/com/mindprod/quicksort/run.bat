@echo off
@echo Testing Quicksort
C:
cd c:\com\mindprod\quicksort

if not exist TestQuickSort.class echo missing TestQuicksort.class
if not exist QuickSort.class echo missing Quicksort.class
echo old classpath=%classpath%

set classpath=.;C:\
java com.mindprod.quicksort.TestQuickSort
rem -30-


