# Начало

## Философия
Первым моим языком был Python (как и у большинства начинающих). Следующим языком стал Java, так как он заворожил своим синтаксисом и я подумал: а что если я создам свой язык программирования со своим синтаксисом? И я создаю.

## Синтаксис языка
Мой язык имеет синтаксис, похожий на Java (на чем он и был написан), C-подобные языки (с их namespace и <<< и т.д.), на Rust (с его Err, Ok, Panic и т.д.) и многие другие языки.

Пример программы **Hello World** на языке **JUnior**:
---
```C++
##! bin\\compilate\\file\\JUnior.exe
##! Windows x64 --102
workspace(){
  nameplace(){
    name: 'Hello_World'
    format: '.ju'
  }
  diskplace(){
    BasePath: '~\\Desktop'
    ProjectPath: '@!Basepath\\test\\@!namespace'
  }
  dataplace(){
    lib(){
        BasePath: 'utilman\\util'  
        mainPath: '@!BasePath\\main\\main.jar'
        stdPath: 'utilman\\uril.jar'
        
        wrapper[lib(lib(mainPath || stdPath) || lib(BasePath))]
    }
    exit(){
        Err(-1)
        Okk(0)
        None(?)
        Stop(1)

        wrapper[codeexit(exit(Err || Okk || None || Stop))]
    }
  }
  codeplace(){
    use $dataplace::$path: 'lib/'::wrapper::lib || $path: 'exit/'::wrapper::codeexit ;
    use $codespace::custom.codespace = code(){
        System.out.print('Hello, World') + "\n" >> console;
        System.out.print("status.code[run] << codeexit") >> console;
    }
  }
}
```
---
## Разбор кода
Да, я понимаю что синтаксис слишком замудрен, но если понять,
то вроде должен стать легким (лично для меня).  
Начнем разбор:
```C++
##! bin/compilate/file/JUnior.exe
##! Windows x64 --102
```
Это обязательный комментарий-флаг. Обьясню подробней:
```C++
##! bin/compilate/file/JUnior.exe
``` 
Обозначает: использовать **JUnior.exe** лежащий по пути **bin/compilate/file/**  
По умолчанию используется путь из **path**. Если в **path** лежат больше 1 JUnior, то надо указывать полный глобальный путь, то есть **C:\\** и т.д или указать название **path**, Например: 
```C++
##! $path:'имя path'\\bin\\compilate\\file\\JUnior.exe
```
---
```C++
##! Windows x64 --102
```
Это указание платформы. В основном он не важен, но проверяется и нужен для, Например: 
```C++
$path:'имя path'\\bin\\compilate\\file\\JUnior.exe

dataplace(){
    lib(){
        BasePath: 'utilman\\util'  
        mainPath: '@!BasePath\\main\\main.jar'
        stdPath: 'utilman\\uril.jar'
    }
}
```
и т.д.   
Флаг --102 разбирается на --,1,0,2:  
-  -- это под-главный флаг,   
- 1 - означает что использовать 1 конфиг (для windows),  
- 0 - означает что использовать все из конфига,  
- 2 - означает что выдавать все ошибки.  
---
```C++
workspace(){
    nameplace(){
        ...
    }
    diskplace(){
        ...
    }
    dataplace(){
        lib(){
            ...
        }
        ...
    }
    codeplace(){
        use $codespace::custom.codespace = code(){
            ...
        }
    }
}
```
Это обязательная структура.   
- В ней **workspace()** служит как бы точкой входа, обозначает начало работы кода.  
- Следующее это **nameplace()** - здесь пишется название файла и его раширение(пока только **.ju**, но в будущем здесь могут быть и другие расширения).  
- Следующее это **diskplace()** - здесь пишется базовый путь и путь до проекта.  
- Следующее это **dataplace()**. Он служит местом где перечисляются: 1) библиотеки, 2) коды выхода (если это надо) и т.д  
- Следующее (и самое главное) место, где пишется код это **codeplace()**. Разберем подробнее:  
Строка:
```C++
use $codespace::custom.codespace = code(){
    ...
}
```
Означает что мы используем ссылку на кодовое пространство и используем атрибут кастомное.  
После {} идет наш код.  
В примере выше мы используем еще и
```C++
use $dataplace::$path: 'lib/'::wrapper::lib || $path: 'exit/'::wrapper::codeexit ;
```
Эта строка использует указатель $dataplace (как и все указатели, этот начинается со знака **доллара**) мы передаем ему (через двойные**::**) указатель пути. Так как код уже перещёл в **dataplace** мы передаем ему путь **'lib/'**. Дальше мы передаем ему обертку **wrapper** и название обертки **lib**. Это намного удобней, чем каждый раз перечислять отдельную библиотку.  
  
Через **||** используемые как логическое **и** для каманд мы делаем то же самое олько с кодами выхода.
  
В блоке кода: 
```C++
use $codespace::custom.codespace = code(){
    ...
}
```
Мы пишем
```C++
System.out.print('Hello, World') + "\n" >> console;
```
Здесь можно выжедить синтаксис **Java** 
```C++
System.out.print("Hello, World")
```
И мое добавление 
```C++
... + "\n" >> console;
```
---

## Углубление

### Хранение данных

Дальше разберем хранение данных: строк, чисел и т.д. Я так же я раздеру списки, словари.  
Я напишу пример с хранением всех типов: строк, целых чисел, дробных и т.д.
```C++
##! bin\\compilate\\file\\JUnior.exe
##! Windows x64 --102
workspace(){
  nameplace(){
    name: 'Hello_World'
    format: '.ju'
  }
  diskplace(){
    BasePath: '~\\Desktop'
    ProjectPath: '@!Basepath\\test\\@!namespace'
  }
  dataplace(){
    lib(){
        BasePath: 'utilman\\util'  
        mainPath: '@!BasePath\\main\\main.jar'
        stdPath: 'utilman\\uril.jar'
        StdJUPath: 'utilman\\util\\uril.ju'
        
        wrapper[lib(lib(mainPath || stdPath || StdJUPath) || lib(BasePath))]
    }
    exit(){
        Err(-1)
        Okk(0)
        None(?)
        Stop(1)

        wrapper[codeexit(exit(Err || Okk || None || Stop))]
    }
  }
  codeplace(){
    use $dataplace::$path: 'lib/'::wrapper::lib || $path: 'exit/'::wrapper::codeexit ;
    use $codespace::custom.codespace = code(){
        wrapper[stdJUPath(uril.ju)] >> ?$str || ?$val::$in || ?$val::$dd || ?$var::*;
        localUsing $str == new.$str;
          local $str:: String(): name = 'CreatorJUnior';
          local $str:: Value(): enable_name = 'true'; 
        localUsing $val::$in == new.$in;
          local $in: age = 1;
        localUsing $val::$dd == new.$dd;
          local $dd: pi = 3.1415
        localUsing $var::* == new.$var;
          local $var: a = 10 & 11
        System.out.println("name" + '|' + "enable_name" + '|' + "age" + '|' + "pi" + '|' + "a")
        System.out.print("status.code[run] << codeexit") >> console;
    }
  }
}
```

---
Ну вот я и разобрал базовый пример. По мере дбавление синтаксиса и моих идей я буду расширять синтаксис. 



