====================================================
File Filter Utility / Утилита фильтрации файлов
====================================================

ENGLISH
----------------------------------------------------

Description
-----------
A Java console utility for filtering the contents of text files by data type.

The program accepts multiple input files containing a mix of integers,
floating-point numbers, and strings (one value per line). Each input file
is processed sequentially in the order specified in the command line.

During execution, data is separated by type and written into different
output files.

Data Types:
- Integers
- Floating-point numbers
- Strings


Features
--------
- Support for multiple input files
- Sequential, line-by-line file processing
- Data separation by type:
  - integers
  - floats
  - strings
- Output files are created only if corresponding data exists
- Overwrite or append mode support
- Console statistics output


Output Files
------------
By default, the following files are created in the current directory:

integers.txt
floats.txt
strings.txt

When using output path and prefix options, file names are generated as:

<path>/<prefix>integers.txt
<path>/<prefix>floats.txt
<path>/<prefix>strings.txt


Command Line Options
--------------------
-o <path>    Output directory (default: current directory)
-p <prefix>  Output file name prefix
-a           Append mode (do not overwrite files)
-s           Short statistics
-f           Full statistics

Options -s and -f are mutually exclusive.


Statistics
----------
Short statistics (-s):
- Number of elements per data type

Full statistics (-f):
- Numbers: count, minimum, maximum, sum, average
- Strings: count, shortest length, longest length


Usage Example
-------------
java -jar FilterFile.jar -s -a -p sample- 


Requirements
------------
- Java 17 or higher


Notes
-----
- Data type detection is based on parsing order:
  integer → floating-point → string
- Input files are processed in the order provided
- Output files are created only when data of the corresponding type exists


====================================================
РУССКИЙ
----------------------------------------------------

Описание
--------
Консольная утилита на Java для фильтрации содержимого текстовых файлов
по типам данных.

Программа принимает несколько входных файлов, содержащих вперемешку
целые числа, вещественные числа и строки (по одной записи на строку).
Файлы обрабатываются последовательно, в порядке их указания в командной строке.

В процессе работы данные разделяются по типам и записываются
в отдельные выходные файлы.


Поддерживаемые типы данных
--------------------------
- Целые числа
- Вещественные числа
- Строки


Возможности
-----------
- Поддержка нескольких входных файлов
- Последовательное построчное чтение файлов
- Разделение данных по типам:
  - integers
  - floats
  - strings
- Выходные файлы создаются только при наличии данных
- Поддержка режимов перезаписи и добавления
- Вывод статистики в консоль


Выходные файлы
--------------
По умолчанию создаются файлы в текущей директории:

integers.txt
floats.txt
strings.txt

При использовании параметров пути и префикса имена файлов формируются так:

<path>/<prefix>integers.txt
<path>/<prefix>floats.txt
<path>/<prefix>strings.txt


Параметры командной строки
--------------------------
-o <path>    Путь для выходных файлов (по умолчанию текущая директория)
-p <prefix>  Префикс имён выходных файлов
-a           Режим добавления в существующие файлы
-s           Краткая статистика
-f           Полная статистика

Опции -s и -f являются взаимоисключающими.


Статистика
----------
Краткая статистика (-s):
- Количество элементов каждого типа данных

Полная статистика (-f):
- Числа: количество, минимум, максимум, сумма, среднее значение
- Строки: количество, длина самой короткой и самой длинной строки


Пример запуска
--------------
java -jar FilterFile.jar -s -a -p sample- 


Примечания
----------
- Тип данных определяется попыткой парсинга:
  целое число → вещественное число → строка
- Входные файлы обрабатываются в порядке их указания
- Пустые выходные файлы не создаются
