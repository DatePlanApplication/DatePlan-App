# Contribuindo com o DatePlan

Obrigado pelo interesse! Contribuições são bem-vindas.

## Antes de começar
- Procure nas [issues](../../issues) se o assunto já existe. Para mudanças grandes, abra uma issue antes para alinharmos a ideia.
- Configure o ambiente seguindo o [README](./README.md).

## Fluxo
1. Faça um fork e crie uma branch (`feature/minha-ideia` ou `fix/meu-bug`).
2. Faça commits pequenos e com mensagens claras.
3. Garanta que `./gradlew :androidApp:assembleDebug` passa.
4. Abra um Pull Request preenchendo o template.

## Boas práticas
- Siga o estilo Kotlin oficial (`kotlin.code.style=official`).
- Código compartilhado vai em `shared/commonMain`; só use `androidMain`/`iosMain` quando for específico da plataforma.
- Não inclua segredos, `google-services.json`, keystores nem IDs reais de anúncios.
- Evite logar dados pessoais ou tokens.

## Licença das contribuições

Ao enviar um pull request, você declara que é autor do que está enviando e concorda que a contribuição seja
licenciada sob a [PolyForm Noncommercial 1.0.0](./LICENSE). Você também autoriza o mantenedor a relicenciar o
projeto no futuro, incluindo para uso comercial.
