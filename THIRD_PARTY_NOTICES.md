# Third-Party Notices & Attributions

HexTalk bundles or downloads the following third-party libraries, models, and assets.
Each remains strictly governed by its own license.

## 1. Base Scaffolding & Vosk Android
- **Vosk Android Demo & Library:** `com.alphacephei:vosk-android:0.3.75`
- **Source:** https://github.com/alphacephei/vosk-android-demo
- **License:** Apache License 2.0 (see Apache 2.0 text in Section 7 below)
- **Downloaded Acoustic Models (Apache License 2.0):**
  - Hindi: `vosk-model-small-hi-0.22` (`vosk-model-small-hi-0.22.zip`)
  - Spanish: `vosk-model-small-es-0.42` (`vosk-model-small-es-0.42.zip`)
  - French: `vosk-model-small-fr-0.22` (`vosk-model-small-fr-0.22.zip`)
  - German: `vosk-model-small-de-0.15` (`vosk-model-small-de-0.15.zip`)
  - Japanese: `vosk-model-small-ja-0.22` (`vosk-model-small-ja-0.22.zip`)

## 2. Sherpa-ONNX Runtime
- **Artifact:** `sherpa-onnx-static-link-onnxruntime-2.0.3.aar` (v2.0.3)
- **SHA-256:** `7744a3a8f08f017d59c2d8ed8d9b700345561f5abe9f4e06dc6eaef3a0b977b4`
- **Source:** https://github.com/k2-fsa/sherpa-onnx
- **Copyright:** Next-gen Kaldi / k2-fsa contributors
- **License:** Apache License 2.0 (see Section 7 below)

## 3. NVIDIA Parakeet-TDT 0.6B v2 (ONNX Model Weights)
- **Upstream Model:** `nvidia/parakeet-tdt-0.6b-v2` (NVIDIA Corporation)
- **ONNX Exports Used:**
  - INT8: `csukuangfj/sherpa-onnx-nemo-parakeet-tdt-0.6b-v2-int8` (`encoder.int8.onnx`, `decoder.int8.onnx`, `joiner.int8.onnx`, `tokens.txt`)
  - FP32: `csukuangfj/sherpa-onnx-nemo-parakeet-tdt-0.6b-v2` (`encoder.onnx`, `encoder.weights`, `decoder.onnx`, `joiner.onnx`, `tokens.txt`)
- **License:** Creative Commons Attribution 4.0 International (CC-BY-4.0)
- **Full Text:** https://creativecommons.org/licenses/by/4.0/legalcode

## 4. Moonshine Voice
- **Library:** `ai.moonshine:moonshine-voice:0.1.6`
- **Model Scope:** English streaming weights downloaded by `MicTranscriber`
- **Source:** https://github.com/moonshine-ai/moonshine
- **License:** MIT License
```text
MIT License — Copyright (c) Moonshine AI / Useful Sensors
Permission is hereby granted, free of charge, to any person obtaining a copy of this software
and associated documentation files (the "Software"), to deal in the Software without restriction,
including without limitation the rights to use, copy, modify, merge, publish, distribute,
sublicense, and/or sell copies of the Software, subject to the above copyright notice.
THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND.
