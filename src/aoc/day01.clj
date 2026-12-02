; im learning ok? don't judge, ty.
(ns aoc.day01
  (:require [clojure.string :as str]))

;writing down the functions I think I will use (part 1)
(frequencies ["a" "b" "a"]) ; counts frequencies of the elements in the array
(sort-by val < {:x 1 :y 5 :z 3}) ; sorts them by property/key:value depending on the > or <
(take 1 [10 20 30]) ; takes the first element of the array
(apply * [2 3 4]) ; multiplies them 
(parse-long "42") ; parses int?
(* (parse-long "6") (parse-long "7")) ; multiplies parsed int

(def input (slurp "inputs/day01.txt"))

(def int-input (map parse-long (str/split-lines input)))

(def answer-part-1 (apply * (map key (take 3 (sort-by val > (frequencies int-input))))))
(def answer-part-2 (apply * (map key (take 3 (sort-by val < (frequencies int-input))))))
(println answer-part-1 answer-part-2)