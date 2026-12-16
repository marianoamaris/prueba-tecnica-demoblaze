function fn() {
  var Base64 = Java.type('java.util.Base64');
  var JString = Java.type('java.lang.String');
  var System = Java.type('java.lang.System');

  var config = {
    baseUrl: karate.properties['baseUrl'] || 'https://api.demoblaze.com',

    // El frontend de demoblaze envía el password codificado en Base64 (btoa).
    toBase64: function (texto) {
      return Base64.getEncoder().encodeToString(new JString(texto).getBytes('UTF-8'));
    },

    // Usuario único por ejecución para que "crear usuario nuevo" sea repetible.
    nuevoUsuario: function () {
      return 'qa_karate_' + System.currentTimeMillis() + '_' + Math.floor(Math.random() * 1000);
    }
  };

  karate.configure('logPrettyRequest', true);
  karate.configure('logPrettyResponse', true);
  karate.configure('connectTimeout', 15000);
  karate.configure('readTimeout', 15000);
  return config;
}
