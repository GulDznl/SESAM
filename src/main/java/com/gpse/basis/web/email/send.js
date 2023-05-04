
/**
 * MailDev - send.js -- send a few emails for testing
 *
 * Run this to send emails to port 1025 for testing MailDev during development
 *   node test/scripts/send.js
 */
// We add this setting to tell nodemailer the host isn't secure during dev
process.env.NODE_TLS_REJECT_UNAUTHORIZED = '0'

const path = require('path')
const fs = require('fs')
const nodemailer = require('nodemailer')

// https://github.com/minimaxir/big-list-of-naughty-strings
// const blns = require('blns');

const blns = fs.readFileSync(path.join(__dirname, './resources/blns.txt'))
const utf8sampler = fs.readFileSync(path.join(__dirname, './resources/utf-8-sampler.html'))
const punkBandsHtml = fs.readFileSync(path.join(__dirname, './resources/punk-bands.html'))
const formHtml = fs.readFileSync(path.join(__dirname, './resources/simple-form.html'))
// var utf8demo = fs.readFileSync(path.join(__dirname, './resources/utf-8-demo.html'))
// var utf8quickbrown = fs.readFileSync(path.join(__dirname, './resources/utf-8-quickbrown.html'))

// Create a transport with MailDev's default receiving port
const transporter = nodemailer.createTransport({
  port: 1025
})

// Message
const message = {
  from: 'Johnny Utah <johnny.utah@fbi.gov>',
  to: 'Angelo Pappas <angelo.pappas@fbi.gov>',
  subject: 'You were right.',
  text: 'They are surfers.'
}

// Messages list
const messages = [
  // Plain text email
  {
    from: 'Johnny Utah <johnny.utah@fbi.gov>',
    to: 'Angelo Pappas <angelo.pappas@fbi.gov>',
    subject: 'You were right.',
    text: 'They are surfers.'
  },

  // HTML email w/ image
  {
    from: 'Bodhi <bodhi@gmail.com>',
    to: 'Johnny Utah <johnny.utah@fbi.gov>',
    subject: 'The ultimate price',
    text: 'If you want the ultimate, you\'ve got to be willing to pay the ultimate price. \nIt\'s not tragic to die doing what you love.',
    html: '<!DOCTYPE html><html><head></head><body style="background:#eee;font-family:sans-serif;padding:2em 2em">' +
          '<h1>Point Break</h1>' +
          '<img src="http://farm8.staticflickr.com/7337/11784709785_bbed9bae7d_m.jpg">' +
          '<p>If you want the ultimate, you\'ve got to be willing to pay the ultimate price. <br>It\'s not tragic to die doing what you love.</p>' +
          '<p><strong>- Bodhi</strong></p>' +
          '</body></html>'
  },
  {
    from: 'Bodhi <bodhi@gmail.com>',
    to: 'Johnny Utah <johnny.utah@fbi.gov>',
    subject: 'Have a sample of this',
    text: utf8sampler,
    html: utf8sampler
  },

  //
  /*
  {
    from: 'Bodhi <bodhi@gmail.com>',
    to: 'Johnny Utah <johnny.utah@fbi.gov>',
    subject: 'UTF-8 demo',
    text: utf8demo,
    html: utf8demo
  },

  //
  {
    from: 'Bodhi <bodhi@gmail.com>',
    to: 'Johnny Utah <johnny.utah@fbi.gov>',
    subject: 'UTF-8 quickbrown',
    text: utf8quickbrown,
    html: utf8quickbrown
  },

  //
  {
    from: 'Bodhi <bodhi@gmail.com>',
    to: 'Johnny Utah <johnny.utah@fbi.gov>',
    subject: 'UTF-8 subject / Я могу есть / ᛁᚳ᛫ᛗᚨᚷ᛫ᚷᛚᚨᛋ / 𐌼𐌰𐌲 𐌲𐌻𐌴𐍃 𐌹̈𐍄𐌰𐌽 / Μπορώ να φάω / 私はガ / ฉันกินก / 我能吞下 / ฉันกินก / ཤེལ་སྒོ་ཟ་ནས་ / אני יכול / მინას ვჭამ / لا يؤلمني / Mogę jeść szkło / Tsésǫʼ yishą́ągo / ⡍⠜⠇⠑⠹ ⠺',
    text: 'This test is only for subject.'
  }
  */

]

function sendEmails (logErrors) {
  messages.forEach(function (message) {
    transporter.sendMail(message, function (err, info) {
      if (logErrors && err) { return console.log('Test email error: ', err) }
      if (info) {
        console.log('Test email sent: ' + info.response)
      }
    })
  })
}

function sendEmail (message, logErrors) {
  transporter.sendMail(message, function (err, info) {
    if (logErrors && err) { return console.log('Test email error: ', err) }
    if (info) {
      console.log('Test email sent: ' + info.response)
    }
  })
}

// Run once if called directly, otherwise export
//if (require.main === module) { sendEmails(true) } else { module.exports = sendEmails }
if (require.main === module) { sendEmail(message) } else { module.exports = sendEmail }
