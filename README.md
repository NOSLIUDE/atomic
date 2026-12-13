# Atomic Player IPTV (Android — Kotlin + Jetpack Compose)

Projeto Android completo baseado no diagrama de layout de 14 telas do **Atomic Player IPTV**, com estética **Atomic 3D**, **Cases de Blu-ray 3D** para Filmes e Séries, **Media3 ExoPlayer** integrado e workflow pronto para compilar no **GitHub Actions**.

## Telas Incluídas
1. **01. Splash Screen** — Emblema atômico orbital animado + LIVE / VOD / SÉRIES.
2. **02. Dashboard Account** — Seleção de método (Xtream Code, M3U8 URL, M3U8 File, .TXT Listas) + Contas Salvas.
3–6. **Telas de Conexão** — Xtream Code, M3U8 URL, M3U8 File (seletor SAF) e .TXT Listas (extrator automático de URLs).
7. **07. Dashboard Contas** — Gerenciamento completo (Conectar, Editar, Remover, Nova Conta).
8. **08. Dashboard Lista (Hub)** — Bento Grid 3D com relógio, status, CANAIS, FILMES, SÉRIES, EPG e CONFIGURAÇÕES.
9. **09. Dashboard Canais** — Categorias, lista com favoritos/busca, EPG e mini-player Media3.
10. **10A / 10B. Filmes** — Grade com **Cases de Blu-ray 3D** + Tela Extra de Sinopse e Ficha Técnica.
11. **11A / 11B. Séries** — Grade com **Box Blu-ray 3D** + Tela Extra de Sinopse, Temporadas e Episódios.
12. **12. Configurações** — Contas, Player, Teste de Velocidade, VPN e Atualização da Lista.

## Como Compilar no GitHub Actions
1. Crie um repositório no GitHub e envie todos os arquivos desta pasta.
2. Acesse a aba **Actions** no GitHub e execute o workflow **Build Atomic Player IPTV APK** (ou faça um `git push` na branch `main`).
3. Ao finalizar, baixe o APK em **Artifacts -> atomic-player-iptv-debug**.
