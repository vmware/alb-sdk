<!-- sdk/python/REVIEW.md. Owned through CODEOWNERS. -->
<!-- Loaded from the base ref only. Change it only through an owner-approved PR. -->

# Review guidance: sdk:python

Rules from past reviews, placed in `sdk/python` because they name code here or apply to it.

## Rules

- [ ] In Ansible module helpers (avi/sdk/utils/ansible_utils.py), keep secrets out of module output, `fail_json` and logs: remove or mask session/CSRF tokens (`api_context`), and mask every field in `avi_ansible_api`'s `sensitive_fields` (its `redact_keys`), not only a literal `password` key. <!-- id: sdk-python-6e7f20 -->

## Needs triage

<!-- Unconfirmed rules. Applied in review, capped at P2 and labeled unconfirmed; a 👎 or an ignored finding gets the rule silenced or removed, a fixed one counts toward promoting it to Rules. -->

- [ ] In SDK uploads that checksum the file before passing the same handle to avi.sdk.utils.multipart_encoder.MultipartEncoder, fh.seek(0) first or the body is sent empty. <!-- id: sdk-python-a004b8 -->
- [ ] For SDK/Ansible file uploads, validate the file size against the upload timeout (default 300 s) and warn or fail early rather than timing out mid-upload. <!-- id: sdk-python-2c201f -->
- [ ] In tests, do not mutate unrelated config objects (e.g. `useraccountprofile`) beyond what the scenario needs, and reuse existing api session fixtures rather than creating extra `api1`/`api2` clients. <!-- id: sdk-python-ff7042 -->

## Silenced

_None._
