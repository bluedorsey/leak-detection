<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:cb2d3e,50:ef473a,100:ffb347&height=230&section=header&text=Gas%20Leak%20Detection&fontSize=58&fontColor=ffffff&animation=twinkling&fontAlignY=38&desc=IoT%20safety%20that%20sniffs%20trouble%20before%20you%20do&descSize=21&descAlignY=62" alt="Gas Leak Detection banner" width="100%"/>

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=21&duration=2800&pause=800&color=EF473A&center=true&vCenter=true&width=720&lines=ESP8266+%2B+gas+sensor+%2B+servo+valve;Live+readings+in+your+pocket;Loud+siren+and+push+alerts+on+a+leak;Lock+the+gas+with+a+tap+and+your+fingerprint" alt="Typing animation"/>

<br/><br/>

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase_RTDB-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Arduino](https://img.shields.io/badge/NodeMCU-ESP8266-00979D?style=for-the-badge&logo=arduino&logoColor=white)

**A smart LPG safety system: a NodeMCU watches the air, an Android app shows it live and lets you shut the gas off remotely.**

</div>

---

## 🔥 How it works

```text
 Gas sensor ──▶ NodeMCU ESP8266 ──Wi-Fi──▶ Firebase Realtime Database ◀──▶ Android app
                 │   ▲                         (device_1)
                 │   └── commands: lock / unlock
                 ├──▶ Servo   (turns the gas valve)
                 ├──▶ Relay   (switches electricity)
                 └──▶ Buzzer  (local alarm)
```

The device and app share one record in Firebase:

| Field | Meaning |
|---|---|
| `gas_value` | Latest sensor reading |
| `safety` | `safe` or unsafe, based on the threshold |
| `status` | `locked` or `unlocked` (gas valve) |
| `lights` | Relay / lights state |
| `last_updated` | Timestamp of the last update |

## 📱 The app

| Screen | What you get |
|---|---|
| **Monitor** | System status, live gas value against the threshold, a "last hour" gas trend, and a clear safe or warning message |
| **Alert settings** | Toggle the loud siren and phone push notifications |
| **Control** | Big **LOCK GAS / UNLOCK GAS** button, electricity status, and an **auto-lock** after 15 minutes of inactivity |
| 🔐 **Biometric check** | Sensitive actions are protected by the phone's biometric prompt |
| 🔔 **Gas Alert!** | A notification fires when the gas value passes the safe threshold |

Built with Jetpack Compose, Navigation, ViewModel and Firebase Realtime Database.

## 🔌 Hardware

See [`circuit_image.png`](circuit_image.png) for the wiring diagram:

- NodeMCU **ESP8266** microcontroller
- **Gas sensor** module (analog reading)
- **Servo motor** to actuate the gas valve
- **5V relay** module
- **Piezo buzzer**
- DC power adapter with a barrel-jack terminal

The device sketch is [`node_mcu_code.ino`](node_mcu_code.ino) (currently an empty placeholder in this repo).

## 🚀 Run the app

1. Open the project in **Android Studio**.
2. Create a Firebase project with **Realtime Database**, add the Android app, and place its `google-services.json` in `app/`.
3. Make sure your device writes to the `device_1` node.
4. Build and run:

```bash
git clone https://github.com/bluedorsey/leak-detection.git
cd leak-detection
./gradlew assembleDebug
```

> ⚠️ This is a learning and prototype project. Never rely on it as your only gas-safety device.

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:ffb347,50:ef473a,100:cb2d3e&height=100&section=footer" alt="footer" width="100%"/>

<sub>Smell gas? Your phone already knows. 🚨</sub>

</div>
