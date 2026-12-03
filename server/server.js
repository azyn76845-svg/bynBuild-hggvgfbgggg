// خادم وسيط تجريبي. لا تضع مفتاح API داخل تطبيق Android.
const express = require('express');
const app = express();
app.use(express.json());

app.post('/chat', async (req, res) => {
  const message = String(req.body?.message || '').trim();
  if (!message) return res.status(400).json({ error: 'اكتب رسالة أولاً' });

  // لم تتم إضافة مزوّد الذكاء الاصطناعي بعد.
  // أضف اتصال المزوّد هنا، واقرأ المفتاح من متغير بيئة محفوظ على الخادم.
  if (!process.env.AI_API_KEY) {
    return res.status(503).json({
      error: 'الخادم غير مربوط بعد: يلزم إعداد مفتاح API لدى ولي أمرك أو مسؤول الخادم.'
    });
  }
  return res.status(501).json({
    error: 'المفتاح موجود، لكن يلزم إعداد موصل مزوّد الذكاء الاصطناعي قبل الاستخدام.'
  });
});

const port = process.env.PORT || 3000;
app.listen(port, () => console.log(`Server listening on ${port}`));
