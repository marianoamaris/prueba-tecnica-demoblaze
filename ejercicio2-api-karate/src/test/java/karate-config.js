function fn() {
  var config = {
    baseUrl: karate.properties['baseUrl'] || 'https://api.demoblaze.com',

    // El frontend de demoblaze envía el password codificado en Base64 (btoa).
    // Nota: Karate serializa estas funciones, por eso cada una resuelve sus clases Java.
    toBase64: function (texto) {
      var Base64 = Java.type('java.util.Base64');
      var JString = Java.type('java.lang.String');
      return Base64.getEncoder().encodeToString(new JString(texto).getBytes('UTF-8'));
    },

    // Usuario único por ejecución para que "crear usuario nuevo" sea repetible.
    nuevoUsuario: function () {
      var System = Java.type('java.lang.System');
      return 'qa_karate_' + System.currentTimeMillis() + '_' + Math.floor(Math.random() * 1000);
    }
  };

  karate.configure('logPrettyRequest', true);
  karate.configure('logPrettyResponse', true);
  karate.configure('connectTimeout', 15000);
  karate.configure('readTimeout', 15000);
  return config;
}
