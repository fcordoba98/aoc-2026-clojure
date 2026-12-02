(ns aoc.day02
  (:require [clojure.string :as str]))

(def input (cons \r (remove #{\newline \return} (slurp "inputs/day02.txt"))))
(def pair-input (partition 2 1 input))
(def pattern {\r 1 \o 2 \y 3 \g 4 \b 5 \v 6})

(defn robot-movement [start-point finish-point]
  (let [response (mod (- (pattern finish-point) (pattern start-point)) 6)]
    (if (== response 0)
      (+ response 6)
      response)))

(map #(robot-movement (first %) (second %)) pair-input)

(def total-movement
  (apply + (map #(robot-movement (first %) (second %)) pair-input)))

total-movement

;........part 2

(def long-pattern {\r 1 \o 6 \y 5 \g 4 \b 3 \v 2})
(def long-input (apply str (sort-by long-pattern input)))
(def long-pair-input (partition 2 1 long-input))


(def total-long-movement
  (apply + (map #(robot-movement (first %) (second %)) long-pair-input)))

total-long-movement