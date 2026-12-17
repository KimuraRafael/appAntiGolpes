package br.com.appantigolpes.captura

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

class ServicoNotificacoes : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val extras = sbn.notification.extras
        val remetente = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()
        val texto = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()
        Log.d("AppAntigolpe", "app=${sbn.packageName} remetente=$remetente texto=$texto")
    }
}