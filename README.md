# 📺 AulaAndroid Tube

Aplicativo Android de reprodução de vídeos desenvolvido como projeto de estudo da plataforma Android.

---

## 📱 Funcionalidades

- Tela de seleção de vídeos armazenados localmente no app
- Reprodução de vídeos com controles de **play** e **pause**
- Navegação entre vídeos com botões de **próximo** e **anterior**
- Barra de progresso (SeekBar) interativa e sincronizada com o vídeo
- Exibição do tempo atual e tempo total do vídeo
- Botão para voltar à tela de seleção

---

## 🗂️ Estrutura do Projeto

```
seekbarvideo/
├── java/
│   ├── MainActivity.java           # Tela do player de vídeo
│   └── VideoSelectorActivity.java  # Tela de seleção de vídeos
├── res/
│   ├── layout/
│   │   ├── activity_main.xml           # Layout do player
│   │   ├── activity_video_selector.xml # Layout da seleção
│   │   └── item_video.xml              # Layout de cada item da lista
│   └── raw/
│       ├── videoa.mp4
│       ├── videob.mp4
│       └── videoc.mp4
```

---

## 🚀 Como executar

1. Clone o repositório
2. Abra no **Android Studio**
3. Adicione seus vídeos na pasta `res/raw/` com os nomes `videoa`, `videob` e `videoc`
4. Execute em um emulador ou dispositivo físico com Android

---

## 🛠️ Tecnologias utilizadas

- Java
- Android SDK
- `VideoView` para reprodução de vídeos
- `SeekBar` para controle de progresso
- `MediaPlayer.OnPreparedListener` para sincronização
- `Handler` para atualização periódica da barra de progresso

---

## 👨‍💻 Desenvolvido em

Centro Paula Souza (CPS) — Aula de Desenvolvimento Android
