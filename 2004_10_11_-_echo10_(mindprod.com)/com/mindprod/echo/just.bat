REM Just.bat just copy crucial files to E:\mindprod

SET VER=10
set OLDVER=00
set package=echo
set qpackage=com\mindprod\%package%
set jarname=C:\com\mindprod\%package%\%package%.jar
C:
CD C:\%qpackage%

describe %package%.use "precis of EchoServer"
copy %package%.use E:\mindprod\zips\java\%package%.txt
rem create jar in app package
c:
cd \
jar.exe -cvfm %jarname%  %qpackage%\main.mft  %qpackage%\*.class

CD C:\%qpackage%

REM add with full folder names
WZZIP -uP E:\mindprod\zips\java\%package%%VER%.zip C:\%qpackage%\*.class C:\%qpackage%\*.java C:\%qpackage%\*.use C:\%qpackage%\*.bat C:\%qpackage%\*.jar C:\%qpackage%\*.mft MasterDistribution.site
describe E:\mindprod\zips\java\%package%%ver%.zip "HTTP echo server"
del /E  E:\mindprod\zips\java\%package%%oldver%.zip

REM -30-

