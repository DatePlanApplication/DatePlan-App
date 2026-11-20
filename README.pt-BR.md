<p align="center">
  <img src="docs/logo.png" alt="Logo do DatePlan" width="110">
</p>

<h1 align="center">DatePlan</h1>

<p align="center">
  <b>Planejando momentos juntos.</b><br>
  Aplicativo para casais, feito com Kotlin Multiplatform e Compose Multiplatform.
</p>

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=mayckgomes.com.dateplan">Google Play</a> ·
  <a href="https://dateplanapp.netlify.app">Site</a> ·
  <a href="./README.md">English</a> ·
  <a href="https://github.com/DatePlanApplication">Organização</a>
</p>

---

O DatePlan dá ao casal **um lugar privado** para a relação: planejar o próximo encontro, guardar as memórias que
importam e ver quantos dias vocês estão juntos. Funciona offline, tem 7 idiomas e usa uma API REST própria
([`dateplan-api-v2`](https://github.com/DatePlanApplication/dateplan-api-v2)).

## Funcionalidades

- **Compromissos:** criar, editar e apagar, com ícones por categoria, aviso de dois compromissos no mesmo dia e lembretes.
- **Relacionamento:** vínculo entre duas contas por convite (enviar, aceitar ou recusar), data de início, **dias juntos** e encerramento.
- **Memórias:** registrar, editar e rever momentos importantes.
- **Widget na tela inicial (Android):** dias juntos sem abrir o app, feito com Glance.
- **Offline first:** tudo é guardado localmente; o app diferencia *sem internet* de *servidor indisponível*.
- **Conta:** e-mail e senha ou login com Google, login automático, alterar nome e senha, excluir conta.
- **Personalização:** tema claro, escuro ou do sistema e horário do lembrete.
- **7 idiomas:** inglês, português, espanhol, francês, italiano, japonês e hindi.

## Status

| Plataforma | Situação |
|---|---|
| Android (SDK mínimo 24) | Estável, disponível no Google Play |
| iOS | Experimental: a UI compartilhada roda; ainda sem anúncios, push, lembretes locais, widget e login com Google |

## Tecnologias

Kotlin 2.4 · Compose Multiplatform 1.12 · Navigation Compose · Koin · Ktor 3.6 (CIO no Android, Darwin no iOS) ·
SQLDelight 2.3 · Multiplatform Settings · KSafe · Firebase (Auth, FCM, Crashlytics, Performance) · AdMob · Glance ·
WorkManager e AlarmManager · Credential Manager · Coil · Gradle (Kotlin DSL) · AGP 9 · GitHub Actions.

## Arquitetura

MVVM com `StateFlow`, casos de uso e fluxo *cache primeiro, depois rede*.

**Offline versus servidor fora do ar.** O estado da rede é decidido apenas pelo resultado das requisições, sem checar a
conectividade do aparelho:

| Resultado da requisição | Estado |
|---|---|
| Falha de DNS ou rede inacessível | `Offline` |
| Conexão recusada, timeout, HTTP 502 / 503 / 504 | `Maintenance` (servidor indisponível) |
| Qualquer outra resposta do servidor (2xx, 4xx, 500 isolado) | `Online` |

**Autenticação.** Os tokens ficam em armazenamento criptografado (KSafe). O cliente Ktor renova o token sozinho e só
encerra a sessão quando o refresh token é rejeitado (400, 401 ou 403), nunca por falha de rede.

## Estrutura

- [`/androidApp`](./androidApp): app Android (Activity, manifest, widget, alarmes, FCM, AdMob).
- [`/shared`](./shared/src): código compartilhado (UI, domínio, dados, DI e recursos).
  - `commonMain`: código comum; `androidMain` e `iosMain`: implementações de cada plataforma (`expect/actual`).
- [`/iosApp`](./iosApp): projeto Xcode que hospeda a UI compartilhada (experimental).

## Como rodar (Android)

**Pré-requisitos:** JDK 17+, Android Studio recente, um projeto no [Firebase](https://console.firebase.google.com),
um client ID OAuth do tipo **Web** (Google Cloud Console) e um backend DatePlan rodando.

1. Clone o repositório.
2. Crie o `androidApp/google-services.json` no console do Firebase para o package `mayckgomes.com.dateplan`
   (ou o seu, se alterar o `applicationId`). O [`google-services.json.example`](./androidApp/google-services.json.example)
   serve só para **compilar**.
3. Copie `local.properties.example` para `local.properties` e preencha:

| Chave | Obrigatória | Descrição |
|---|---|---|
| `GOOGLE_WEB_CLIENT_ID` | para login com Google | client ID OAuth **Web** |
| `API_BASE_URL` | sim | URL do backend. Padrão `http://10.0.2.2:8080` (HTTP só em debug) |
| `ADMOB_APP_ID`, `ADMOB_BANNER_*` | não | IDs do AdMob; sem eles usam-se os IDs de teste do Google |

4. Rode:

```bash
./gradlew :androidApp:assembleDebug
```

> ⚠️ Nunca use IDs reais do AdMob em desenvolvimento nem clique em anúncios reais: isso pode suspender a conta.
> **Builds de release dependem do `local.properties`**: sem ele usam anúncios de teste e apontam para `10.0.2.2`.

**Backend:**). Rode localmente e aponte
`API_BASE_URL` para ele. O emulador [`DatePlan-API`](https://github.com/DatePlanApplication/DatePlan=API).enxerga o `localhost` do computador como `10.0.2.2`.

## iOS (experimental)

Em um Mac com Xcode, ajuste `API_BASE_URL` em [`iosApp/Configuration/Config.xcconfig`](./iosApp/Configuration/Config.xcconfig),
abra `iosApp/iosApp.xcodeproj` e rode em um simulador ou aparelho.

## Roadmap e limitações

- [ ] Testes automatizados (ainda não existem)
- [ ] iOS: lembretes locais, push, anúncios, widget e login com Google
- [ ] Recuperação automática quando a conexão ou o servidor voltar
- [ ] Capturas de tela e uma demo curta neste README

## Contribuindo

Veja o [CONTRIBUTING.md](./CONTRIBUTING.md) e siga o [Código de Conduta](./CODE_OF_CONDUCT.md).
Para vulnerabilidades, **não** abra issue pública: veja o [SECURITY.md](./SECURITY.md).

## Licença

Código *source-available* sob a [PolyForm Noncommercial 1.0.0](./LICENSE): você pode ler, estudar, modificar e usar para
fins **não comerciais** (pessoal, estudo, pesquisa, hobby, instituições sem fins lucrativos). Uso comercial exige
autorização por escrito do autor. O nome "DatePlan", o logotipo e os ícones do app **não** estão cobertos pela licença:
forks devem usar nome e identidade visual próprios.

## Créditos

Logo e animação de carregamento feitos pelo autor · ícones do [Google Fonts (Material Symbols)](https://fonts.google.com/icons) ·
fonte Alexandria sob a SIL Open Font License.
