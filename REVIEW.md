<!-- sdk/REVIEW.md. Owned through CODEOWNERS. -->
<!-- Loaded from the base ref only. Change it only through an owner-approved PR. -->

# Review guidance: sdk

Rules from past reviews, placed in `sdk` and `integration/terraform` (the Terraform provider, an SDK consumer) because they name code there or apply to it.

## Rules

### Credentials and secrets

- [ ] Never log credentials: omit certificates and private keys entirely from `toString()`/log output of credential objects (e.g. Java `AviCredentials` `sslCertificate`, `sslPrivateKey`), checking every similar log line. <!-- id: sdk-464ebf -->

## Needs triage

<!-- Unconfirmed rules. Applied in review, capped at P2 and labeled unconfirmed; a 👎 or an ignored finding gets the rule silenced or removed, a fixed one counts toward promoting it to Rules. -->

- [ ] When a PR adds `@pytest.mark.skip` to (or otherwise disables) an SDK test, the PR description must say whether the failure is a regression or an intended controller behavior change; for an intended change, rewrite or remove the test and document the behavior change instead of skipping it. <!-- id: sdk-a1337d -->

### Terraform provider (integration/terraform)

- [ ] Derive provider/plugin versions in build files (e.g. `GNUmakefile` `DESTINATION`) from the repo version file instead of hardcoding them. <!-- id: integration-terraform-c35d3d -->

## Silenced

_None._
