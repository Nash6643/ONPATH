package com.pathvision.app.ar

import com.google.ar.core.Session
import com.pathvision.app.data.AppLogger

object ArSessionDiagnostics {

    fun logSessionState(session: Session?, phase: String) {
        if (session == null) {
            AppLogger.d("AR Session [$phase]: null")
            return
        }
        AppLogger.d("AR Session [$phase]: active instance ready")
    }
}