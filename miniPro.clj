
;this took way longer then i care to admit and works only when the wind is blowing east at 5 mph, i think

(ns miniPro
    (:gen-class))
(def listPlz (list #(apply + %) #(apply * %) #(apply max %) first rest concat))
(def final (list))
(defn -main [& args]
    (def final
        (vec
        (for [temp listPlz]
            (temp '(3 4)))))
    (println final))

