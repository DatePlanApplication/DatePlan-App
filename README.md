# DatePlan 💕

Aplicativo para casais organizarem compromissos, memórias e a vida a dois. Disponível no Google Play.

Feito com **Kotlin Multiplatform** e **Compose Multiplatform**, com backend em Spring Boot (repositório separado: `dateplan-api-v2`).

## Status

| Plataforma | Situação |
|------------|----------|
| Android    | ✅ Funcional |
| iOS        | 🚧 Experimental: o login com Google ainda não está implementado |

## Estrutura

- [`/androidApp`](./androidApp): aplicativo Android (Activity, notificações, widget, alarmes, Firebase, AdMob).
- [`/shared`](./shared/src): código compartilhado (UI Compose, dados, domínio, DI com Koin, SQLDelight).
  - `commonMain`: código comum a todas as plataformas.
  - `androidMain` / `iosMain`: implementações específicas de cada plataforma.
- [`/iosApp`](./iosApp): ponto de entrada iOS (SwiftUI).

## Pré-requisitos

- JDK 17+
- Android Studio recente (com Android SDK)
- Um projeto no [Firebase](https://console.firebase.google.com) (Cloud Messaging, Crashlytics, Performance)
- Um client ID OAuth do tipo **Web** no Google Cloud Console (login com Google)
- Um backend DatePlan rodando (veja abaixo)

## Como rodar (Android)

1. Clone o repositório.
2. Crie seu `androidApp/google-services.json` pelo console do Firebase, usando o package `mayckgomes.com.dateplan`
   (ou o seu, se você alterar o `applicationId`). Há um modelo em
   [`androidApp/google-services.json.example`](./androidApp/google-services.json.example), suficiente apenas para **compilar**.
3. Copie `local.properties.example` para `local.properties` e preencha:
   - `GOOGLE_WEB_CLIENT_ID`: client ID OAuth Web.
   - `API_BASE_URL`: URL do backend (padrão `http://10.0.2.2:8080`, o localhost visto pelo emulador).
   - IDs do AdMob são opcionais. Sem eles, o app usa os IDs de teste do Google.
4. Rode:

```bash
./gradlew :androidApp:assembleDebug
```

> ⚠️ Nunca use os IDs reais do AdMob em builds de desenvolvimento nem clique em anúncios reais: isso pode suspender a conta.

## Backend

O app consome uma API REST própria (autenticação JWT com refresh, relacionamentos, compromissos, memórias, convites e notificações).
Para rodar o app de ponta a ponta é preciso uma instância dessa API apontada por `API_BASE_URL`.

## Contribuindo

Veja [CONTRIBUTING.md](./CONTRIBUTING.md). Participar implica seguir o [Código de Conduta](./CODE_OF_CONDUCT.md).
Para vulnerabilidades, siga o [SECURITY.md](./SECURITY.md).

## Licença

Código sob a licença [PolyForm Noncommercial 1.0.0](./LICENSE): você pode ler, estudar, modificar e usar para fins **não comerciais** (pessoal, estudo, pesquisa, hobby, instituições sem fins lucrativos). Uso comercial **não** é permitido sem autorização por escrito do autor. É um projeto *source-available*, não open source segundo a OSI.

O nome "DatePlan", o logotipo e os ícones do app são identidade do projeto e **não** estão cobertos pela licença do código:
forks devem usar nome e identidade visual próprios. A fonte Alexandria é distribuída sob a SIL Open Font License.
