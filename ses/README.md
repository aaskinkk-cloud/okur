# ses/

Okur sesinin (Piper) dosyaları. GitHub Actions "Okur sesi dosyalarını indir" iş akışıyla dolar.
Okur önce buradan, yoksa asıl kaynaktan (huggingface / jsdelivr / cdnjs) indirir.

`st3-*` ve `ort131*`: film sesleri (Supertonic 3, Supertone Inc.; kod MIT, model OpenRAIL-M; int8 dönüşümü k2-fsa/sherpa-onnx). Stüdyo Android uygulaması da `st3-*` dosyalarını buradan indirir: adlarını ve içeriklerini değiştirme.
