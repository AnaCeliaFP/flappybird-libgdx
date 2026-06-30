# flappybird

Este trabalho foi desenvolvido como o 2º Trabalho Prático da disciplina de
Linguagem de Programação II, do 3º ano do curso técnico em Informática do Centro
Federal de Educação Tecnológica de Minas Gerais (CEFET-MG), Campus Contagem,
lecionado pelo professor Alisson Rodrigo dos Santos. A atividade tem como tema o
desenvolvimento de um jogo digital 2D, Flappy Bird, utilizando a biblioteca LibGDX,
explorando conceitos fundamentais de Programação Orientada a Objetos (POO) e
organização modular de software. Acesse o relatório completo: [Relatório Flappy Bird.pdf](https://github.com/user-attachments/files/29486743/Relatorio.Flappy.Bird.pdf)


Informações sobre o LibGDX:

A [libGDX](https://libgdx.com/) project generated with [gdx-liftoff](https://github.com/libgdx/gdx-liftoff).

This project was generated with a template including simple application launchers and an `ApplicationAdapter` extension that draws libGDX logo.

## Platforms

- `core`: Main module with the application logic shared by all platforms.
- `lwjgl3`: Primary desktop platform using LWJGL3; was called 'desktop' in older docs.

## Gradle

This project uses [Gradle](https://gradle.org/) to manage dependencies.
The Gradle wrapper was included, so you can run Gradle tasks using `gradlew.bat` or `./gradlew` commands.
Useful Gradle tasks and flags:

- `--continue`: when using this flag, errors will not stop the tasks from running.
- `--daemon`: thanks to this flag, Gradle daemon will be used to run chosen tasks.
- `--offline`: when using this flag, cached dependency archives will be used.
- `--refresh-dependencies`: this flag forces validation of all dependencies. Useful for snapshot versions.
- `build`: builds sources and archives of every project.
- `cleanEclipse`: removes Eclipse project data.
- `cleanIdea`: removes IntelliJ project data.
- `clean`: removes `build` folders, which store compiled classes and built archives.
- `eclipse`: generates Eclipse project data.
- `idea`: generates IntelliJ project data.
- `lwjgl3:jar`: builds application's runnable jar, which can be found at `lwjgl3/build/libs`.
- `lwjgl3:run`: starts the application.
- `test`: runs unit tests (if any).

Note that most tasks that are not specific to a single project can be run with `name:` prefix, where the `name` should be replaced with the ID of a specific project.
For example, `core:clean` removes `build` folder only from the `core` project.
