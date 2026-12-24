;; The first three lines of this file were inserted by DrRacket. They record metadata
;; about the language level of this file in a form that our tools can easily process.
#reader(lib "htdp-beginner-reader.ss" "lang")((modname hz-attenuation-curve) (read-case-sensitive #t) (teachpacks ()) (htdp-settings #(#t constructor repeating-decimal #f #t none #f () #f)))
;; Frequency is Number[0, 20000]
;; interp. Represent Hz level in a track.

(define F0 0.0)
(define F1 528.0)
(define F2 963.0)

#;
  (define (fn-for-frequency f)
    (... f))

;; Template rules used:
;; - atomic non-distinct: Number[0, 20000]


;; Attenuation is Number[0.0, 1.0]
;; interp. Represent factor attenuation level in a track.

(define A0 0.0)
(define A1 0.5)
(define A2 1.0)

#;
  (define (fn-for-attenuation a)
    (... a))

;; Template rules used:
;; - atomic non-distinct: Number[0.0, 1.0]



;; Frequency Attenuation -> Frequency
;; produce the resulting frequency in Hz after subtracting attenuation a from f

(check-expect (calculate-attenuation-hz 0.0 0.0)  0.0)
(check-expect (calculate-attenuation-hz 528 0.5)  527.5)
(check-expect (calculate-attenuation-hz 963 1.0)  962.0)

; (define (calculate-attenuation-hz f a) 0)  ;stub

; <template from Frequency, Attenuation>

(define (calculate-attenuation-hz f a)
  (- f a))

